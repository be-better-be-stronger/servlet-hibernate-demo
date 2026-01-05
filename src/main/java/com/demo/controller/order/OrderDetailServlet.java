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

public class OrderDetailServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;
	private OrderService orderService = new OrderServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        AuthUser au = (AuthUser) SessionUtils.get(req, SessionAttr.AUTH_USER);      
        
        Integer orderId = RequestUtils.paramIntRequire(req, "id");  

        var order = orderService.getDetail(au.getId(), orderId);
        req.setAttribute("order", order);
        
        String msg = RequestUtils.paramTrimToNull(req, "msg");
        String err = RequestUtils.paramTrimToNull(req, "err");
        
        req.setAttribute("msg", msg);
        req.setAttribute("err", err);

        req.getRequestDispatcher("/WEB-INF/views/order/detail.jsp").forward(req, resp);
    }
}

