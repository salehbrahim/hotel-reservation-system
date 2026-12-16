package database;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {

    public static void main(String[] args) {

        try (Connection con = DatabaseConnection.getConnection()) {

            System.out.println("Connection successful!");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}