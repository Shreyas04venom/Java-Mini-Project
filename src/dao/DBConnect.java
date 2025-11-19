package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

@SuppressWarnings("ALL")
public class DBConnect {
    private static final String URL = "jdbc:mysql://localhost:3306/scholarship_db";
    private static final String USER = "root";
    private static final String PASSWORD = "Shreyas@5835";
    private static Connection connection;

    public static Connection getConnection() {
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to database!");
            return connection; // <-- RETURN connection here
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
            return null; // only if failed
        }
    }

    public static void close() {
        try {
            if (connection != null) {
                connection.close();
                System.out.println("Database connection closed!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
