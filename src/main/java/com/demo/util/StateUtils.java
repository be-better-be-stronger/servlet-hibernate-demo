// com.demo.util.StateUtils
package com.demo.util;

import jakarta.servlet.http.HttpServletRequest;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

public class StateUtils {

    public static String buildQuery(HttpServletRequest req, String... keys) {
        Map<String, String> params = new LinkedHashMap<>();
        for (String k : keys) {
            String v = req.getParameter(k);
            if (v != null && !v.isBlank()) params.put(k, v);
        }
        if (params.isEmpty()) return "";
        StringBuilder sb = new StringBuilder("?");
        params.forEach((k, v) -> {
            if (sb.length() > 1) sb.append("&");
            sb.append(k).append("=")
              .append(URLEncoder.encode(v, StandardCharsets.UTF_8));
        });
        return sb.toString();
    }
}
