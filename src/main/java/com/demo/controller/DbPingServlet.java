package com.demo.controller;

import java.io.IOException;

import org.hibernate.Session;

import com.demo.config.HibernateUtil;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DbPingServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/plain; charset=UTF-8");
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Object one = s.createNativeQuery("SELECT 1").getSingleResult();
            resp.getWriter().println("DB OK: " + one);
        }
    }
}
