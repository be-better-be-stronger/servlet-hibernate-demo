package com.demo.util;

import java.math.BigDecimal;

import com.demo.exception.BadRequestException;

import jakarta.servlet.http.HttpServletRequest;

public final class RequestUtils {
	private RequestUtils() {}

    public static String paramTrimToNull(HttpServletRequest req, String name) {
        return trimToNull(req.getParameter(name));
    }

    public static Integer paramIntOrNull(HttpServletRequest req, String name) {
        return parseIntOrNull(req.getParameter(name));
    }

    public static BigDecimal paramBigDecimalOrNull(HttpServletRequest req, String name) {
        return parseBigDecimalOrNull(req.getParameter(name));
    }
    
    public static Integer paramIntOrDefault(HttpServletRequest req, String name, int def) {
    	return parseIntOrDefault(req.getParameter(name), def);
    }
    
    public static int paramIntRequire(HttpServletRequest req, String name)  {
        Integer v = paramIntOrNull(req, name);
        if (v == null) throw new BadRequestException("Missing or invalid parameter: " + name);
        return v;
    }
    
    public static String paramStringRequire(HttpServletRequest req, String name) {
        String v = paramTrimToNull(req, name);
        if (v == null) throw new BadRequestException("Missing or invalid parameter: " + name);
        return v;
    }

    // core methods
    private static Integer parseIntOrNull(String s) { 
    	if (s == null) return null;
	    s = s.trim();
	    if (s.isEmpty()) return null;
	    try { return Integer.valueOf(s); } catch (NumberFormatException e) { return null; }
    }
    private static BigDecimal parseBigDecimalOrNull(String s) { 
    	if (s == null) return null;
	    s = s.trim();
	    if (s.isEmpty()) return null;
	    try { return new BigDecimal(s); } catch (NumberFormatException e) { return null; }
    }
    public  static String trimToNull(String s) { 
    	if (s == null) return null;
	    s = s.trim();
	    return s.isEmpty() ? null : s;
    }
    
    private static int parseIntOrDefault(String s, int def) {
        if (s == null) return def;

        s = s.trim();
        if (s.isEmpty()) return def;

        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return def;
        }
    }

}
