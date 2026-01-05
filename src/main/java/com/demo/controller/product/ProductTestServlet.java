package com.demo.controller.product;

import java.io.IOException;
import java.util.List;

import org.hibernate.Session;

import com.demo.config.HibernateUtil;
import com.demo.entity.Product;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProductTestServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/plain; charset=UTF-8");

        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            List<Product> list = s.createQuery(
                "select p from Product p join fetch p.category",
                Product.class
            ).getResultList();

            resp.getWriter().println("Total products: " + list.size());
            for (Product p : list) {
                resp.getWriter().println(
                    p.getId() + " | " +
                    p.getName() + " | " +
                    p.getCategory().getName()
                );
            }
        }
    }
}
