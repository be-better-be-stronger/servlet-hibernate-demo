package com.demo.util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

public final class SessionUtils {

    private SessionUtils() {}

    public static void set(HttpServletRequest req, SessionAttr key, Object value) {
    	HttpSession session = req.getSession(true);
        session.setAttribute(key.name(), value);
    }
    
    public static void set(HttpServletRequest req, String key, Object value) {
    	HttpSession session = req.getSession(true);
        session.setAttribute(key, value);
    }

    @SuppressWarnings("unchecked")
    public static <T> T get(HttpServletRequest req, SessionAttr key) {
    	HttpSession session = req.getSession(false);
        return session == null ? null : (T) session.getAttribute(key.name());
    }

    public static void remove(HttpServletRequest req, SessionAttr key) {
        HttpSession session = req.getSession(false);
        if (session != null) {
			session.removeAttribute(key.name());
		}
    }
}
