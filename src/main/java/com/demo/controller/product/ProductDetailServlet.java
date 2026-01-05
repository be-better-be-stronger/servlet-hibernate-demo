package com.demo.controller.product;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.ProductDTO;
import com.demo.service.ProductService;
import com.demo.service.impl.ProductServiceImpl;
import com.demo.util.RequestUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProductDetailServlet extends BaseServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private final ProductService productService = new ProductServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = RequestUtils.paramIntRequire(req, "id");

		ProductDTO product = productService.getProductDetail(id);

		req.setAttribute("product", product);
		req.getRequestDispatcher("/WEB-INF/views/product/detail.jsp").forward(req, resp);

	}

}
