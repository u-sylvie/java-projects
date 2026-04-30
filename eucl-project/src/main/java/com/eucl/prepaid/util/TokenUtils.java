package com.eucl.prepaid.util;

import java.security.SecureRandom;

public final class TokenUtils {
    private static final SecureRandom RANDOM = new SecureRandom();

    private TokenUtils() {
    }

    public static String generate16DigitToken() {
        StringBuilder builder = new StringBuilder(16);
        for (int i = 0; i < 16; i++) {
            builder.append(RANDOM.nextInt(10));
        }
        return builder.toString();
    }

    public static String formatToken(String token) {
        if (token == null || token.length() != 16) {
            return token;
        }
        return token.substring(0, 4) + "-" + token.substring(4, 8) + "-"
                + token.substring(8, 12) + "-" + token.substring(12, 16);
    }
}
