package com.bms.app.util;

import java.sql.*;

public class DBConnection {
    private static String url= "jdbc:mysql://localhost:3306/bank";
    private static String username="root";
    private static String password="DUnasa_123";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url,username,password);
    }
}
