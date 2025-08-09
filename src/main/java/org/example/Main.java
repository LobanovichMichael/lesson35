package org.example;

import java.sql.*;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        JDBCManager manager = new JDBCManager();
        UserDao dao = new UserDao(manager.getConnection());
        try {
            ArrayList<User> users = (ArrayList<User>) dao.getAllUsers();
            for (User u : users) {
                System.out.println(u.toString());
            }
        } catch (SQLException e) {
            System.out.println("Не удалось выполнить запрос");
        }


//        Connection connection = null;
//        try {
//            connection = DriverManager.getConnection(url, user, password);
//            System.out.println("Успешное подключение к PostgreSQL!");
//            // Ваши операции с БД...
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }

//        try (Statement statement = connection.createStatement()) {
//            statement.execute("drop table if exists buba");
//            statement.executeUpdate("CREATE TABLE IF NOT EXISTS buba (id SERIAL PRIMARY KEY, name VARCHAR(50))");
//
//            // Вставка данных
//            statement.executeUpdate("INSERT INTO buba (name) VALUES ('Михаил')");
//            statement.executeUpdate("INSERT INTO buba (name) VALUES ('Иван')");
//            statement.executeUpdate("INSERT INTO buba (name) VALUES ('Пётр')");
//            statement.executeUpdate("INSERT INTO buba (name) VALUES ('Денис')");
//
//            // Чтение данных
//            ResultSet resultSet = statement.executeQuery("SELECT * FROM buba");
//            while (resultSet.next()) {
//                System.out.println(resultSet.getInt("id") + ": " + resultSet.getString("name"));
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
    }
}