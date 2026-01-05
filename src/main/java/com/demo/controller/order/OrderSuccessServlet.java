package com.demo.controller.order;


import java.io.IOException;

import com.demo.controller.BaseServlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;

public class OrderSuccessServlet extends BaseServlet {

	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/order/success.jsp").forward(req, resp);
    }
}

