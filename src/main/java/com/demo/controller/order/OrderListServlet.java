package com.demo.controller.order;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.AuthUser;
import com.demo.service.OrderService;
import com.demo.service.impl.OrderServiceImpl;
import com.demo.util.RequestUtils;
import com.demo.util.SessionAttr;
import com.demo.util.SessionUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class OrderListServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;
	private OrderService orderService = new OrderServiceImpl();  

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        AuthUser au = SessionUtils.get(req, SessionAttr.AUTH_USER);  

        int page = RequestUtils.paramIntOrDefault(req, "page", 1);
        int size = RequestUtils.paramIntOrDefault(req, "size", 10);

        long total = orderService.countMyOrders(au.getId());
        var orders = orderService.listMyOrders(au.getId(), page, size);

        req.setAttribute("orders", orders);
        req.setAttribute("page", page);
        req.setAttribute("size", size);
        req.setAttribute("total", total);

        req.getRequestDispatcher("/WEB-INF/views/order/list.jsp").forward(req, resp);
    }
}
