package org.academy;

import org.academy.util.ConnectionManager;

import java.sql.*;

public class Main {
    public static void main(String[] args) throws ClassNotFoundException {

        try (Connection connection = ConnectionManager.open()) {
            System.out.println("Соединение установлено!");
            String sql = "INSERT INTO person (username, password, email) VALUES ('gleb', '1234', 'test@gmail.com')";

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.execute();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}