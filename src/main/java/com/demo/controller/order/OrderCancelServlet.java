package com.demo.controller.order;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.AuthUser;
import com.demo.exception.AppException;
import com.demo.service.OrderService;
import com.demo.service.impl.OrderServiceImpl;
import com.demo.util.RequestUtils;
import com.demo.util.SessionAttr;
import com.demo.util.SessionUtils;
import com.demo.util.UrlUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class OrderCancelServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;
    private final OrderService orderService = new OrderServiceImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        AuthUser au = (AuthUser) SessionUtils.get(req, SessionAttr.AUTH_USER);
        int orderId = RequestUtils.paramIntRequire(req, "id");        

        try {
            orderService.cancelOrder(au.getId(), orderId);
            resp.sendRedirect(req.getContextPath() + "/orders/detail?id=" + orderId + "&msg=" + UrlUtils.encode("Cancel OK"));
        } catch (AppException e) {
            resp.sendRedirect(req.getContextPath() + "/orders/detail?id=" + orderId + "&err=" + UrlUtils.encode(e.getMessage()));
        }
    }
}
