package bd.edu.seu.libraryssystem.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBSingleton { // Renamed for clarity

    private static final String DB_URL = "jdbc:mysql://localhost:3306/library_system";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Jihad@017533";

    // Load driver once
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        // ALWAYS return a new connection.
        // The calling code (Controller) is responsible for closing it.
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}