package com.demo.controller.product;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.PageResult;
import com.demo.dto.ProductDTO;
import com.demo.dto.ProductQueryState;
import com.demo.service.CategoryService;
import com.demo.service.ProductService;
import com.demo.service.impl.CategoryServiceImpl;
import com.demo.service.impl.ProductServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProductListServlet extends BaseServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private final ProductService productService = new ProductServiceImpl();
	private final CategoryService categoryService = new CategoryServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		// 1. read params
		ProductQueryState s = ProductQueryState.from(req);

		// 2. call service
		PageResult<ProductDTO> pageResult = productService.getProducts(
				s.getPage(), s.getSize(), s.getQ(), s.getCat(), s.getSort(), s.getDir());

		req.setAttribute("categories", categoryService.getAll());
		req.setAttribute("pageResult", pageResult);

		// 3. forward sang JSP
		req.getRequestDispatcher("/WEB-INF/views/product/product-list.jsp").forward(req, resp);
	}
	
	



}
