package com.demo.service.impl;

import java.lang.module.ModuleDescriptor.Requires;
import java.math.BigDecimal;
import java.util.List;

import org.hibernate.StaleObjectStateException;

import com.demo.dao.CartDao;
import com.demo.dao.OrderDao;
import com.demo.dao.impl.CartDaoImpl;
import com.demo.dao.impl.OrderDaoImpl;
import com.demo.dto.OrderDetailDTO;
import com.demo.entity.Cart;
import com.demo.entity.CartItem;
import com.demo.entity.Order;
import com.demo.entity.OrderItem;
import com.demo.entity.OrderStatus;
import com.demo.entity.Product;
import com.demo.exception.BadRequestException;
import com.demo.exception.ConflictException;
import com.demo.exception.NotFoundException;
import com.demo.persistence.TxTemplate;
import com.demo.service.OrderService;
import com.demo.validator.Require;

import jakarta.persistence.OptimisticLockException;

public class OrderServiceImpl implements OrderService {

	private final OrderDao orderDao = new OrderDaoImpl();
	private final CartDao cartDao = new CartDaoImpl();

	@Override
	public Integer placeOrder(Integer userId) {
		int maxAttempts = 2; // 1 lần + retry 1 lần
		for (int attempt = 1; attempt <= maxAttempts; attempt++) {
			try {
				return placeOrderOne(userId); // hàm của mày, 1 transaction
			} catch (StaleObjectStateException | OptimisticLockException e) {

				if (attempt == maxAttempts) {
					throw new ConflictException("Sản phẩm vừa được người khác mua. Vui lòng thử lại.");
				}
			}
		}
		throw new IllegalStateException("Unreachable");
	}

	@Override
	public OrderDetailDTO getDetail(Integer userId, Integer orderId) {
		Integer uId = Require.positive(userId, "userId");
		Integer oId = Require.positive(orderId, "orderId");
		return TxTemplate.execute(s -> {
			s.setDefaultReadOnly(true);
			Order o = Require.found(orderDao.findByIdWithItems(s, uId, oId), "Order not found");
			return OrderDetailDTO.toDTO(o);
		});
	}

	@Override
	public List<Order> listMyOrders(Integer userId, Integer page, Integer size) {
		Integer uId = Require.positive(userId, "userId");		
		int p = (page == null) ? 1 : Require.positive(page, "page");
	    int pageSize = (size == null) ? 10 : Require.positive(size, "size");
	    
		return TxTemplate.execute(s -> {
			s.setDefaultReadOnly(true);
			return orderDao.findByUser(s, uId, p, pageSize);
		});
	}

	@Override
	public long countMyOrders(Integer userId) {
		Integer uId = Require.positive(userId, "userId");
		return TxTemplate.execute(s -> orderDao.countByUser(s, uId));
	}

	private Integer placeOrderOne(Integer userId) {
		return TxTemplate.execute(session -> {

			// 1) load cart + items + product (fetch join)
			Cart cart = cartDao.findByUserIdWithItems(session, userId);
			if (cart == null || cart.getItems() == null || cart.getItems().isEmpty()) {
				throw new BadRequestException("Cart is empty");
			}

			// 2) tạo Order (Aggregate Root)
			Order order = new Order();
			order.setUser(cart.getUser()); // user đã được fetch cùng cart
			order.setStatus(OrderStatus.PLACED);

			BigDecimal total = BigDecimal.ZERO;

			// 3) convert CartItem -> OrderItem (snapshot unit_price)
			for (CartItem ci : cart.getItems()) {
				int qty = ci.getQty();
				if (qty <= 0)
					throw new BadRequestException("Invalid qty");

				Product p = ci.getProduct(); // đã fetch join
				if (p == null)
					throw new NotFoundException("Cart item missing product");

				// (optional nhưng rất nên) check stock + trừ stock
				if (p.getStock() < qty) {
					throw new BadRequestException("Out of stock: " + p.getName());
				}
				p.setStock(p.getStock() - qty); // dirty checking → UPDATE products

				OrderItem oi = new OrderItem();
				oi.setProduct(p);
				oi.setQty(qty);
				oi.setUnitPrice(p.getPrice());

				order.addItem(oi); // nhớ setOrder 2 chiều (trong method addItem đã có)

				total = total.add(p.getPrice().multiply(BigDecimal.valueOf(qty)));
			}

			order.setTotal(total);

			// 4) persist order graph (cascade -> order_items)
			orderDao.save(session, order);

			// 5) clear cart
			// remove cart entity luôn, DB sẽ cascade cart_items (nếu mapping orphanRemoval)
			cart.getItems().clear(); // orphanRemoval=true sẽ delete items

			session.flush(); // để chắc chắn có id nếu IDENTITY

			return order.getId();
		});
	}

	@Override
	public void cancelOrder(Integer userId, Integer orderId) {
		Integer uId = Require.positive(orderId, "orderId");
		Integer oId = Require.positive(orderId, "orderId");
		int maxAttempts = 2;

		for (int attempt = 1; attempt <= maxAttempts; attempt++) {
			try {
				cancelOrderOne(uId, oId);
				return;
			} catch (StaleObjectStateException | OptimisticLockException e) {
				if (attempt == maxAttempts) {
					throw new ConflictException("Đơn hàng vừa thay đổi. Vui lòng thử lại.", e);
				}
			}
		}
		throw new IllegalStateException("Unreachable");

	}

	private void cancelOrderOne(Integer userId, Integer orderId) {
		TxTemplate.execute(s -> {
			Order o = Require.found(orderDao.findByIdWithItems(s, userId, orderId), "Order not found");
			OrderStatus st = o.getStatus();
			if (st == null || !st.canCancel()) {
				throw new BadRequestException("Order cannot be canceled at status: " + String.valueOf(st));
			}

			// hoàn kho
			for (OrderItem i : o.getItems()) {
				Product p = i.getProduct();
				p.setStock(p.getStock() + i.getQty()); // dirty check + @Version
			}

			// cập nhật trạng thái
			o.setStatus(OrderStatus.CANCELED);
			o.setCancelledAt(java.time.LocalDateTime.now());

			return null;
		});
	}

}
