package com.demo.controller.category;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.entity.Category;
import com.demo.service.CategoryService;
import com.demo.service.impl.CategoryServiceImpl;
import com.demo.util.RequestUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CategoryDetailServlet extends BaseServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final CategoryService service = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
        throws ServletException, IOException {

        Integer id = RequestUtils.paramIntRequire(req, "catId");

        Category c = service.getByIdWithProducts(id); // fetch join

        req.setAttribute("category", c);
        req.getRequestDispatcher("/WEB-INF/views/category/category-detail.jsp").forward(req, resp);
    }
}
