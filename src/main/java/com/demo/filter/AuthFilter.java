package com.demo.filter;

import java.io.IOException;

import com.demo.dto.AuthUser;
import com.demo.util.SessionAttr;
import com.demo.util.SessionUtils;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AuthFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        HttpSession session = req.getSession(false);
        AuthUser au = (session == null) ? null : (AuthUser) SessionUtils.get(req, SessionAttr.AUTH_USER);

        if (au == null) {
        	String path = req.getRequestURI().substring(req.getContextPath().length()); // bỏ contextPath
            boolean isLoginPage = "/login".equals(path);

            if (!isLoginPage) {
                String fullPath = path + (req.getQueryString() != null ? "?" + req.getQueryString() : "");
                SessionUtils.set(req, SessionAttr.REDIRECT_AFTER_LOGIN, fullPath); // set() nên tạo session nếu chưa có
            }

            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
        chain.doFilter(request, response);
    }


}
