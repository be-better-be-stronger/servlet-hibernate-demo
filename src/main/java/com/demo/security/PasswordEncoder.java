package com.demo.security;

import org.mindrot.jbcrypt.BCrypt;

public final class PasswordEncoder {

    private static final int STRENGTH = 10; // 10–12 là chuẩn

    private PasswordEncoder() {}

    public static String hash(String rawPassword) {
        if (rawPassword == null) {
            throw new IllegalArgumentException("Password must not be null");
        }
        return BCrypt.hashpw(rawPassword, BCrypt.gensalt(STRENGTH));
    }

    public static boolean matches(String rawPassword, String hashedPassword) {
        if (rawPassword == null || hashedPassword == null) return false;
        return BCrypt.checkpw(rawPassword, hashedPassword);
    }
}
