package com.demo.controller.account;

import java.io.IOException;

import com.demo.controller.BaseServlet;
import com.demo.dto.AuthUser;
import com.demo.exception.AppException;
import com.demo.service.UserService;
import com.demo.service.impl.UserServiceImpl;
import com.demo.util.SessionAttr;
import com.demo.util.SessionUtils;
import com.demo.util.UrlUtils;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AccountSettingsServlet extends BaseServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final UserService userService = new UserServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setAttribute("msg", req.getParameter("msg"));
        req.setAttribute("err", req.getParameter("err"));
        req.getRequestDispatcher("/WEB-INF/views/account/settings.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        AuthUser au = SessionUtils.get(req, SessionAttr.AUTH_USER);     

        try {
            userService.disableAccount(au.getId());
            req.getSession().invalidate();
            resp.sendRedirect(req.getContextPath()
                    + "/account/register?msg=" + UrlUtils.encode("Account disabled – profile deleted"));
            return;
        } catch (AppException e) {
            resp.sendRedirect(req.getContextPath()
                    + "/account/delete?err=" + UrlUtils.encode(e.getMessage()));
            return;
        }
    }

}
