package com.app;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    // Register user
    public boolean register(User user) {
        boolean result = false;
        try {
            Connection conn = DBConnection.getConnection();

            // Check if user exists
            PreparedStatement check = conn.prepareStatement("SELECT * FROM users WHERE email=?");
            check.setString(1, user.getEmail());
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                System.out.println("User with email " + user.getEmail() + " already exists!");
                return false; // Email already exists
            }

            // Insert new user
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO users(username,email,password) VALUES(?,?,?)");
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            int i = ps.executeUpdate();
            System.out.println("Rows inserted: " + i);

            if (i > 0) result = true;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    // Login user
    public User login(String email, String password) {
        User user = null;
        try {
            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(
                    "SELECT * FROM users WHERE email=? AND password=?");
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                System.out.println("User logged in: " + email);
            } else {
                System.out.println("Login failed for email: " + email);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }
}
