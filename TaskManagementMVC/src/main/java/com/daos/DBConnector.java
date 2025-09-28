package com.daos;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnector {
    private static Connection con = null;

    public static Connection getConnection() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection("jdbc:mysql://localhost:3306/taskdb", "root", "Sivanesh123"); 
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
