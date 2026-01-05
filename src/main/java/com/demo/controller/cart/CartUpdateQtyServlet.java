package com.demo.controller.cart;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.AuthUser;
import com.demo.service.CartService;
import com.demo.service.impl.CartServiceImpl;
import com.demo.util.RequestUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class CartUpdateQtyServlet extends BaseServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final CartService cartService = new CartServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        	AuthUser au = (AuthUser) req.getSession().getAttribute("AUTH_USER");
             
            int cartItemId = RequestUtils.paramIntRequire(req, "cartItemId");
            int qty = RequestUtils.paramIntRequire(req, "qty");

            cartService.updateQty(au.getId(), cartItemId, qty);

            resp.sendRedirect(req.getContextPath() + "/cart");
            return;
		
    }
}
