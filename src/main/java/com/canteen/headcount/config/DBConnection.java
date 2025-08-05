package com.canteen.headcount.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // Update these values with your MySQL connection details
    private static final String url = "jdbc:mysql://bidtef4pps01.apac.bosch.com:3306/bidp1_cgs";

    private static final String username = "nas2nh3";
    private static final String password = "TravelWorld@6784";

    private DBConnection() {
    }

    public static Connection getConnection() {
        try {
            // Load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            e.printStackTrace();

        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }
}
