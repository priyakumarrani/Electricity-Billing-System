package com.billingsystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtil {

    private static final String JDBC_URL =
        "jdbc:mysql://localhost:3306/electricitydb?useSSL=false&serverTimezone=UTC";

    private static final String DB_USER = "root";

    /*
     * IMPORTANT:
     * Replace this with your local MySQL password.
     *
     * Do NOT upload this file containing your real password
     * to GitHub.
     */
    private static final String DB_PASSWORD = "YOUR_MYSQL_PASSWORD";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(
                "MySQL JDBC Driver not found. " +
                "Add MySQL Connector/J to the project.",
                e
            );
        }
    }

    private DBUtil() {
        // Prevent object creation
    }

    public static Connection getConnection() throws SQLException {

        return DriverManager.getConnection(
            JDBC_URL,
            DB_USER,
            DB_PASSWORD
        );
    }
}