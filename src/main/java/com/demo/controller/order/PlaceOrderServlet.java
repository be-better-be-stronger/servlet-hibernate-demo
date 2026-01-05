package com.demo.controller.order;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import com.demo.controller.BaseServlet;
import com.demo.dto.AuthUser;
import com.demo.exception.ConflictException;
import com.demo.service.OrderService;
import com.demo.service.impl.OrderServiceImpl;
import com.demo.util.SessionAttr;
import com.demo.util.SessionUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class PlaceOrderServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;
	private OrderService orderService = new OrderServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        AuthUser au = SessionUtils.get(req, SessionAttr.AUTH_USER);
        
        try {
            Integer orderId = orderService.placeOrder(au.getId());
            resp.sendRedirect(req.getContextPath() + "/orders/success?id=" + orderId);
        } catch (ConflictException e) {
            String msg = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
            resp.sendRedirect(req.getContextPath() + "/cart?err=" + msg);
        }
    }
}