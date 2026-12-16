package com.sembako.sembako_app;

public class UserSession {
    private static String username;
    private static String role; // "ADMIN" atau "PELANGGAN"

    public static void login(String user, String userRole) {
        username = user;
        role = userRole;
    }

    public static void logout() {
        username = null;
        role = null;
    }

    public static String getUsername() {
        return username;
    }

    public static String getRole() {
        return role;
    }

    public static boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(role);
    }
}