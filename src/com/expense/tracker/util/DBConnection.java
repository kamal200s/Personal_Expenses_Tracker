package com.expense.tracker.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
    		"jdbc:oracle:thin:@localhost:1521/orclxDB";
    private static final String USER = "system";
    private static final String PASSWORD = "Kamal2003";

    public static Connection getConnection() {
    		Connection con = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con= DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
		return con;
    }
}