package com.demo.controller.product;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.ProductDTO;
import com.demo.exception.AppException;
import com.demo.service.CategoryService;
import com.demo.service.ProductService;
import com.demo.service.impl.CategoryServiceImpl;
import com.demo.service.impl.ProductServiceImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProductCreateServlet extends BaseServlet {
    private static final long serialVersionUID = 1L;

    private final ProductService productService = new ProductServiceImpl();
    private final CategoryService categoryService = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("categories", categoryService.getAll());
        req.setAttribute("p", new ProductDTO(null, "", null, null, null, null));
        req.getRequestDispatcher("/WEB-INF/views/product/create.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        ProductDTO dto = ProductDTO.from(req);
        try {  
            productService.create(dto); // implement giống update nhưng persist
            req.getSession().setAttribute("msg", "Create thành công!");
            resp.sendRedirect(req.getContextPath() + "/products");
            return;

        } catch (AppException ex) {
            req.setAttribute("error", ex.getMessage());
            req.setAttribute("categories", categoryService.getAll());                      
            req.setAttribute("p", dto);
            req.getRequestDispatcher("/WEB-INF/views/product/create.jsp").forward(req, resp);
            return;
        }
    }

   
}
