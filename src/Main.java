package ui;

import dao.DBConnect;
import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        // Test DB Connection
        Connection connection = DBConnect.getConnection();
        if (connection != null) {
            System.out.println("Database connection: SUCCESS");
        } else {
            System.out.println("Database connection: FAILED");
            return;
        }

        // Launch JavaFX app (use MainApp for UI)
        MainApp.main(args);

        // Close DB connection if you open/hold it globally (optional)
        // DBConnect.close();
    }
}
