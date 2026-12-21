package myjdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyJdbcConnection {
    private final static String URL = "jdbc:postgresql://localhost:5432/postgres";
    private final static String USERNAME = "postgres";
    private final static String PASSWORD = "1234";

    public static Connection connection () throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}
