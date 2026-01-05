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

public class AdminFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        AuthUser au = SessionUtils.get(req, SessionAttr.AUTH_USER);
        
        if (au == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        if (!au.isAdmin()) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        chain.doFilter(request, response);
    }
}

