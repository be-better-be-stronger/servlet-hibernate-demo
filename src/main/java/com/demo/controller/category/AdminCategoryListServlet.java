package com.demo.controller.category;

import java.io.IOException;
import java.util.List;

import com.demo.controller.BaseServlet;
import com.demo.entity.Category;
import com.demo.service.CategoryService;
import com.demo.service.impl.CategoryServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminCategoryListServlet extends BaseServlet{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final CategoryService service = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Category> categories = service.getAll();
        
        req.setAttribute("categories", categories);
        req.setAttribute("msg", req.getParameter("msg"));
        req.setAttribute("err", req.getParameter("err"));

        req.getRequestDispatcher("/WEB-INF/views/category/category-list.jsp").forward(req, resp);
    }

}
