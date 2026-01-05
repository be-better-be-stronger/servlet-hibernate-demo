package com.demo.controller.product;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.exception.AppException;
import com.demo.service.ProductService;
import com.demo.service.impl.ProductServiceImpl;
import com.demo.util.RequestUtils;
import com.demo.util.StateUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProductDeleteServlet extends BaseServlet {
	private static final long serialVersionUID = 1L;

	private final ProductService productService = new ProductServiceImpl();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			Integer id = RequestUtils.paramIntRequire(req, "id");
			boolean deleted = productService.deactivateById(id);
			req.getSession().setAttribute("msg",
					deleted ? "Delete thành công (ID=" + id + ")" : "Không tìm thấy product để xóa (ID=" + id + ")");
			String state = StateUtils.buildQuery(req, "q", "cat", "sort", "dir", "size", "page");
			resp.sendRedirect(req.getContextPath() + "/products" + state);
			return;

		} catch (AppException ex) {
			req.getSession().setAttribute("msg", "Delete thất bại: " + ex.getMessage());
			resp.sendRedirect(req.getContextPath() + "/products");
			return;
		}
	}

}
