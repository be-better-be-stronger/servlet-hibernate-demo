package com.demo.filter;

import java.io.IOException;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.demo.config.HibernateUtil;
import com.demo.persistence.HibernateSessionManager;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletResponse;

public class OpenSessionInViewFilter implements Filter {
	private SessionFactory sf;

	@Override
	public void init(FilterConfig filterConfig) {
		this.sf = HibernateUtil.getSessionFactory();
	}

	@Override
	public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain)
			throws IOException, ServletException {

		Session s = sf.openSession();
		HibernateSessionManager.bind(s);

		try {
			chain.doFilter(req, resp);
		} catch (Exception e) {
			// nếu lỗi mà tx đang mở -> cố gắng rollback (an toàn hơn)
			try {
				if (s.getTransaction().isActive())
					s.getTransaction().rollback();
			} catch (Exception ignore) {}
			((HttpServletResponse) resp).sendError(500);
		} finally {
			HibernateSessionManager.unbind();
			s.close();
		}
	}
}
