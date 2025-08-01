package com.example.app;


import java.sql.*;

public class dbconnection {
    private static String url = "jdbc:mysql://localhost:3306/studentdb";
    private static String user = "root";
    private static String password = "Siva@2025";

    public static Connection getConnection() {
        Connection c = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(url, user, password);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return c;
    }

}
