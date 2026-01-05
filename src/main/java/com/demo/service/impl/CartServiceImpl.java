package com.demo.service.impl;

import com.demo.dao.CartDao;
import com.demo.dao.ProductDao;
import com.demo.dao.UserDao;
import com.demo.dao.impl.CartDaoImpl;
import com.demo.dao.impl.ProductDaoImpl;
import com.demo.dao.impl.UserDaoImpl;
import com.demo.entity.Cart;
import com.demo.entity.CartItem;
import com.demo.entity.Product;
import com.demo.entity.User;
import com.demo.exception.BadRequestException;
import com.demo.exception.NotFoundException;
import com.demo.persistence.TxTemplate;
import com.demo.service.CartService;
import com.demo.validator.Require;
import com.demo.validator.UserValidator;

public class CartServiceImpl implements CartService {

    private final CartDao cartDao = new CartDaoImpl();
    private final UserDao userDao = new UserDaoImpl();
    private final ProductDao productDao = new ProductDaoImpl();

  
    @Override
    public Cart getCartWithItems(Integer userId) {
    	Integer uId = Require.positive(userId, "userId");
        return (Cart) TxTemplate.execute(
        		s -> cartDao.findByUserIdWithItems(s, uId)
        		);
    }

    @Override
    public void add(Integer userId, Integer productId, Integer qty) {    	
		Integer uId = Require.positive(userId, "userId");
		Integer pId = Require.positive(productId, "productId");
    	Integer quantity = Require.positive(qty, "quantity");

       TxTemplate.execute(s -> {
            Cart cart = cartDao.findByUserIdWithItems(s, uId);
            if (cart == null) {
                User u = UserValidator.requireFound(userDao.findById(s, uId)); 
                cart = new Cart();
                cart.setUser(u);
                cartDao.save(s, cart); // persist cart trước
            }
            Product p = Require.found(productDao.findById(s, pId), "Product not found");     
            if (p.getStock() <= 0) throw new BadRequestException("Out of stock");            
            if(quantity + cart.getQtyOf(pId) > p.getStock()) throw new BadRequestException("Not enough stock");
            cart.addOrInc(p, quantity); // dirty checking + cascade            
            return null;
        });
    }

    @Override
    public void updateQty(Integer userId, Integer cartItemId, Integer qty) {
    	Integer uId = Require.positive(userId, "userId");
    	Integer cItemId = Require.positive(cartItemId, "cartItemId");
    	Integer quantity = Require.nonNegative(qty, "qty");
        TxTemplate.execute(s -> {
            Cart cart = cartDao.findByUserIdWithItems(s, uId);
            if (cart == null) throw new NotFoundException("Cart not found");
            CartItem item = Require.found(findItemOwnedByCart(cart, cItemId), "CartItem not found");
            if (quantity == 0) {cart.getItems().remove(item); return null;} // orphanRemoval => DELETE     
            if(quantity > item.getProduct().getStock()) throw new BadRequestException("Not enough stock");            
            else item.setQty(quantity); // dirty checking => UPDATE                        
            return null;
        });
    }

    @Override
    public void removeItem(Integer userId, Integer cartItemId) {
    	Integer uId = Require.positive(userId, "userId");
    	Integer cItemId = Require.positive(cartItemId, "cartItemId");
        TxTemplate.execute(s -> {
            Cart cart = Require.found(cartDao.findByUserIdWithItems(s, uId), "Cart not found");
            CartItem item = Require.found(findItemOwnedByCart(cart, cItemId), "CartItem not found");
            cart.getItems().remove(item); // orphanRemoval => DELETE
            return null;
        });
    }

    @Override
    public void clear(Integer userId) {
    	Integer uId = Require.positive(userId, "userId");
        TxTemplate.execute(s -> {
            Cart cart = Require.found(cartDao.findByUserIdWithItems(s, uId), "Cart not found");
            cart.getItems().clear(); // orphanRemoval => DELETE all items
			return null;
        });
    }

    // ===== helper: đảm bảo cartItemId thuộc cart của user =====
    private CartItem findItemOwnedByCart(Cart cart, int cartItemId) {  
        return cart.getItems().stream().
        		filter(i -> i.getId() != null && i.getId() == cartItemId)
        		.findFirst().orElse(null);
    }
}
