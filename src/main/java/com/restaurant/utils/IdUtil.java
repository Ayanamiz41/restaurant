package com.restaurant.utils;

public class IdUtil {
    public static String randomId8char() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append(chars.charAt((int) (Math.random() * chars.length())));
        }
        return sb.toString();
    }

    public static String randomId8Digit() {
        String chars = "0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append(chars.charAt((int) (Math.random() * chars.length())));
        }
        return sb.toString();
    }

    public static String randomId20Digit() {
        String digits = "0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 20; i++) {
            sb.append(digits.charAt((int) (Math.random() * digits.length())));
        }
        return sb.toString();
    }

    public static String randomId15Digit() {
        String digits = "0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 15; i++) {
            sb.append(digits.charAt((int) (Math.random() * digits.length())));
        }
        return sb.toString();
    }

}
