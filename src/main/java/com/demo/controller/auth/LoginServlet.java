package com.demo.controller.auth;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.AuthUser;
import com.demo.service.AuthService;
import com.demo.service.impl.AuthServiceImpl;
import com.demo.util.RequestUtils;
import com.demo.util.SessionAttr;
import com.demo.util.SessionUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class LoginServlet extends BaseServlet{
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final AuthService authService = new AuthServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/account/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String email = RequestUtils.paramTrimToNull(req, "email");
        String password = RequestUtils.paramTrimToNull(req, "password");

        AuthUser au = authService.login(email, password);
        
        if (au == null) {
            req.setAttribute("error", "Email hoặc mật khẩu không đúng (hoặc tài khoản bị khóa).");
            req.getRequestDispatcher("/WEB-INF/views/account/login.jsp").forward(req, resp);
            return;
        }
        
        HttpSession old = req.getSession(false);
        
        String redirect = null;
        
        if (old != null) {
        	redirect = (String) old.getAttribute(SessionAttr.REDIRECT_AFTER_LOGIN.name());
        	old.invalidate();
        }

        SessionUtils.set(req, SessionAttr.AUTH_USER, au);

        
        if (redirect != null) {
            SessionUtils.remove(req, SessionAttr.REDIRECT_AFTER_LOGIN);
            resp.sendRedirect(req.getContextPath() + redirect);
            return;
        }

        resp.sendRedirect(req.getContextPath() + "/products"); // default
        return;
    }
}

