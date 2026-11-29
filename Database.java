package com.example;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    // Connection settings come from the environment so no credentials live in the
    // repository. Set MYSQL_URL, MYSQL_USER and MYSQL_PASSWORD before running.
    private static final String URL = System.getenv().getOrDefault("MYSQL_URL", "jdbc:mysql://localhost:3306/mynewdatabase");
    private static final String USER = System.getenv().getOrDefault("MYSQL_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("MYSQL_PASSWORD", "");

    @SuppressWarnings("exports")
    public static Connection getConnection() throws SQLException {
        if (PASSWORD.isEmpty()) {
            throw new SQLException("MYSQL_PASSWORD is not set");
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
