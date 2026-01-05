package com.demo.controller.cart;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.AuthUser;
import com.demo.entity.Cart;
import com.demo.service.CartService;
import com.demo.service.impl.CartServiceImpl;
import com.demo.util.SessionAttr;
import com.demo.util.SessionUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class CartViewServlet extends BaseServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private final CartService cartService = new CartServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		AuthUser au = (AuthUser) SessionUtils.get(req, SessionAttr.AUTH_USER);

		Cart cart = cartService.getCartWithItems(au.getId()); // có thể null

		req.setAttribute("cart", cart);

		req.getRequestDispatcher("/WEB-INF/views/cart/cart.jsp").forward(req, resp);

	}
}
