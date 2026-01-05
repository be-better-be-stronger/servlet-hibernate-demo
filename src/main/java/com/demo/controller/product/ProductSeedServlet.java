package com.demo.controller.product;

import java.io.IOException;
import java.math.BigDecimal;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.demo.config.HibernateUtil;
import com.demo.entity.Category;
import com.demo.entity.Product;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ProductSeedServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/plain; charset=UTF-8");

        Transaction tx = null;

        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            tx = s.beginTransaction();

            Category c = s.get(Category.class, 1); // categoryId = 1
            if (c == null) {
                resp.getWriter().println("Category id=1 not found");
                return;
            }

            s.persist(make("Product A", 10, new BigDecimal("19.90"), c));
            s.persist(make("Product B", 5,  new BigDecimal("9.50"),  c));
            s.persist(make("Product C", 20, new BigDecimal("120.00"), c));

            tx.commit();
            resp.getWriter().println("Seed OK (3 products inserted)");
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            resp.getWriter().println("Seed FAILED: " + e.getMessage());
        }
    }

    private Product make(String name, int stock, BigDecimal price, Category c) {
        Product p = new Product();
        p.setName(name);
        p.setStock(stock);
        p.setPrice(price);
        p.setCategory(c);
        return p;
    }
}
