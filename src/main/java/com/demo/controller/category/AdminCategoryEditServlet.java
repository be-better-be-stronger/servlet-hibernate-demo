package com.demo.controller.category;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import com.demo.controller.BaseServlet;
import com.demo.entity.Category;
import com.demo.service.CategoryService;
import com.demo.service.impl.CategoryServiceImpl;
import com.demo.util.RequestUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AdminCategoryEditServlet extends BaseServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final CategoryService service = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Integer id = RequestUtils.paramIntRequire(req, "id");
        Category c = service.getById(id);
        req.setAttribute("category", c);
        req.getRequestDispatcher("/WEB-INF/views/category/edit.jsp").forward(req, resp);
        return;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Integer id = RequestUtils.paramIntRequire(req, "id");
        String name = RequestUtils.paramTrimToNull(req, "name");       

        try {
            service.update(id, name);
            resp.sendRedirect(req.getContextPath() + "/admin/categories?msg=" + enc("Updated successfully"));
            return;
        } catch (Exception e) {
            resp.sendRedirect(req.getContextPath() + "/admin/categories?err=" + enc(e.getMessage()));
            return;
        }
    }

    private static String enc(String s) {
        return URLEncoder.encode(String.valueOf(s), StandardCharsets.UTF_8);
    }
}
