package com.demo.controller.category;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.exception.AppException;
import com.demo.service.CategoryService;
import com.demo.service.impl.CategoryServiceImpl;
import com.demo.util.RequestUtils;
import com.demo.util.UrlUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminCategoryCreateServlet extends BaseServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final CategoryService service = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/category/create.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = RequestUtils.paramTrimToNull(req, "name");     

        try {            
            service.create(name);
            resp.sendRedirect(req.getContextPath()
                    + "/admin/categories?msg=" + UrlUtils.encode("Created successfully"));
        } catch (AppException e) {
            resp.sendRedirect(req.getContextPath()
                    + "/admin/categories?err=" + UrlUtils.encode(e.getMessage()));
        }
    }
}