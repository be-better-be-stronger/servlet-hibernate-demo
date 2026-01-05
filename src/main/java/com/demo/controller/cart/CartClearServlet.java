package com.demo.controller.cart;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.AuthUser;
import com.demo.service.CartService;
import com.demo.service.impl.CartServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class CartClearServlet extends BaseServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final CartService cartService = new CartServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        AuthUser au = (AuthUser) req.getSession().getAttribute("AUTH_USER");

        cartService.clear(au.getId());

        resp.sendRedirect(req.getContextPath() + "/cart");
    }
}
