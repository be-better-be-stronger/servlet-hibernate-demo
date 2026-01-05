package com.demo.controller.cart;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.AuthUser;
import com.demo.service.CartService;
import com.demo.service.impl.CartServiceImpl;
import com.demo.util.RequestUtils;
import com.demo.util.SessionAttr;
import com.demo.util.SessionUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class CartAddServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;
	private final CartService cartService = new CartServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		resp.sendRedirect(req.getContextPath() + "/products");
		return;
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {

		AuthUser au = (AuthUser) SessionUtils.get(req, SessionAttr.AUTH_USER);

		int productId = RequestUtils.paramIntRequire(req, "productId");
		Integer qty = RequestUtils.paramIntOrDefault(req, "qty", 1);

		cartService.add(au.getId(), productId, qty);

		resp.sendRedirect(req.getContextPath() + "/cart");
		return;

	}
}