package com.demo.filter;

import java.io.IOException;
import java.security.SecureRandom;
import java.util.Base64;

import com.demo.util.RequestUtils;
import com.demo.util.SessionAttr;
import com.demo.util.SessionUtils;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CsrfFilter implements Filter {

//    public static final String CSRF_TOKEN_SESSION_KEY = "CSRF_TOKEN";
    public static final String CSRF_PARAM = "_csrf";

    private static final SecureRandom RNG = new SecureRandom();

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        // 1) Ensure session token exists
        String sessionToken = (String) SessionUtils.get(req, SessionAttr.CSRF_TOKEN);
        if (sessionToken == null) {
            sessionToken = generateToken();
            System.out.println("token generated: " + sessionToken);
            SessionUtils.set(req, SessionAttr.CSRF_TOKEN, sessionToken);
            System.out.println("token session key: " + (String)SessionUtils.get(req, SessionAttr.CSRF_TOKEN));
        }

        // 2) Only validate for state-changing methods (POST/PUT/DELETE...)
        String method = req.getMethod();
        if ("POST".equalsIgnoreCase(method)) {
        	
            String requestToken = RequestUtils.paramTrimToNull(req, CSRF_PARAM);
            System.out.println("requestToken: " + requestToken );
            if (requestToken == null || !constantTimeEquals(sessionToken, requestToken)) {
            	System.out.println("không có csrf token");
                resp.sendError(403); // Forbidden
                return;
            }
            System.out.println(requestToken);
        }

        chain.doFilter(request, response);
    }

    private String generateToken() {
        byte[] bytes = new byte[32];
        RNG.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }

    // tránh timing attack (thói quen tốt)
    private boolean constantTimeEquals(String a, String b) {
        if (a == null || b == null) return false;
        if (a.length() != b.length()) return false;
        int result = 0;
        for (int i = 0; i < a.length(); i++) {
            result |= (a.charAt(i) ^ b.charAt(i));
        }
        return result == 0;
    }
}
