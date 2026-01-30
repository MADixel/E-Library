package ru.vsu.cs.MADpixel.ELibrary.infrastructure.persistence.jdbc;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    public static final String URL = "jdbc:postgresql://localhost:5432/yourDB";
    public static final String USER = "User";
    public static final String PASS = "password";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);

    }

}
