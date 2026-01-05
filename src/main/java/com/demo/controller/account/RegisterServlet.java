package com.demo.controller.account;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.exception.AppException;
import com.demo.service.UserService;
import com.demo.service.impl.UserServiceImpl;
import com.demo.util.RequestUtils;
import com.demo.util.UrlUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends BaseServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final UserService userService = new UserServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setAttribute("msg", req.getParameter("msg"));
		req.setAttribute("err", req.getParameter("err"));
		req.getRequestDispatcher("/WEB-INF/views/account/register.jsp").forward(req, resp);
		return;
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		String email = RequestUtils.paramTrimToNull(req, "email");
		String password = RequestUtils.paramTrimToNull(req, "password");
		String fullName = RequestUtils.paramTrimToNull(req, "fullName");
		String phone = RequestUtils.paramTrimToNull(req, "phone");
		String address = RequestUtils.paramTrimToNull(req, "address");

		try {
			userService.register(email, password, fullName, phone, address);
			resp.sendRedirect(req.getContextPath() + "/account/register?msg="
					+ UrlUtils.encode("Register OK – ORM should INSERT users + user_profiles"));
			return;
		} catch (AppException e) {
			resp.sendRedirect(req.getContextPath() + "/account/register?err=" + UrlUtils.encode(e.getMessage()));
			return;
		} 
	}

}
