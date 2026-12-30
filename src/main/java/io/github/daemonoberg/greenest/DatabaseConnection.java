package io.github.daemonoberg.greenest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/greenest";
    private static final String USER = System.getenv("GREENEST_DB_USER");
    private static final String PASSWORD = System.getenv("GREENEST_DB_PASSWORD");
    public Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        return conn;
    }
}
