package com.demo.controller.product;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.ProductDTO;
import com.demo.dto.ProductQueryState;
import com.demo.service.CategoryService;
import com.demo.service.ProductService;
import com.demo.service.impl.CategoryServiceImpl;
import com.demo.service.impl.ProductServiceImpl;
import com.demo.util.RequestUtils;
import com.demo.util.StateUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProductEditServlet extends BaseServlet{

	private static final long serialVersionUID = 1L;

	private final ProductService productService = new ProductServiceImpl();
	private final CategoryService categoryService = new CategoryServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

	    Integer id = RequestUtils.paramIntRequire(req, "id"); 

	    ProductDTO dto = productService.getEdit(id);

	    req.setAttribute("p", dto);
	    req.setAttribute("categories", categoryService.getAll());	    
	    req.setAttribute("state", ProductQueryState.from(req));

	    req.getRequestDispatcher("/WEB-INF/views/product/edit.jsp")
	       .forward(req, resp);
	    return;
	}
	
	
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	    req.setCharacterEncoding("UTF-8");

	    try {
	        Integer id = RequestUtils.paramIntOrNull(req, "id");
	        if (id == null || id <= 0) {
	            resp.sendError(400);
	            return;
	        }

	        // tạo DTO để:
	        // - gọi service.update(dto)
	        // - nếu lỗi thì forward lại form vẫn giữ dữ liệu user vừa nhập
	        ProductDTO dto = ProductDTO.from(req);

	        // gọi service (service đã validate và throw IllegalArgumentException)
	        productService.update(dto);

	        // PRG: redirect để tránh F5 submit lại
	        req.getSession().setAttribute("msg", "Update thành công");	        
	        String state = StateUtils.buildQuery(req, "q","cat","sort","dir","size","page");
	        resp.sendRedirect(req.getContextPath() + "/products" + state);
	        return;

	    } catch (IllegalArgumentException ex) {
	        // validate fail (từ service ném lên)
	        req.setAttribute("error", ex.getMessage());

	        req.setAttribute("p", ProductDTO.from(req));

	        // load lại dropdown categories
	        req.setAttribute("categories", categoryService.getAll()); 
	        req.setAttribute("state", ProductQueryState.from(req));
	        req.getRequestDispatcher("/WEB-INF/views/product/edit.jsp").forward(req, resp);
	        return;
	    } catch (Exception ex) {
	        ex.printStackTrace();
	        resp.sendError(500);
	    }
	}

	


}
