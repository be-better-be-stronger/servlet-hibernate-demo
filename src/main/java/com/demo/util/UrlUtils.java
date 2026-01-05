package com.demo.util;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public final class UrlUtils {
	private UrlUtils() {}

    public static String encode(String value) {
        return URLEncoder.encode(
            String.valueOf(value),
            StandardCharsets.UTF_8
        );
    }
}
