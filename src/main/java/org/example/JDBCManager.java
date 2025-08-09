package org.example;

import java.sql.*;

public class JDBCManager {
    static String url = "jdbc:postgresql://79.174.89.147:15250/lesson34";
    static String user = "user";
    static String password = "Pas1234.";

    private Connection conn;
    public JDBCManager() {
        try {
            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println("Не удалось подключиться к базе данных. Проверьте креды и состояние сервера.");
        }
    }

    public Connection getConnection() {
        return conn;
    }
}
