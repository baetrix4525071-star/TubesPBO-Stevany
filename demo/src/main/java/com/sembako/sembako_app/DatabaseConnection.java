package com.sembako.sembako_app;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {
    // Template koneksi ke Database MySQL (Opsional jika nanti pakai database)
    public static Connection connect() {
        try {
            String url = "jdbc:mysql://localhost:3306/db_sembako";
            String user = "root";
            String password = "";
            return DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            // Mengembalikan null jika belum menggunakan database fisik (menggunakan dummy data)
            return null;
        }
    }
}