package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import db.DBConnection;
import db.DBConnection;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/skillbridge";
    private static final String USER = "postgres";
    private static final String PASSWORD = "050806";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}