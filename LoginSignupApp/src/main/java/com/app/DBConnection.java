package com.app;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection conn;

    public static Connection getConnection() {
        try {
            if (conn == null || conn.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                // Make sure the database name, username, and password are correct
                conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/userdb?useSSL=false&serverTimezone=UTC",
                        "root", // your MySQL username
                        "Chandigarh@2025" // your MySQL password
                );
                System.out.println("Database connected successfully!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }
}
