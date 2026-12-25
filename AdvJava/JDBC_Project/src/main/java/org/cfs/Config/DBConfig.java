package org.cfs.Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DBConfig {
    static String url="jdbc:mysql://localhost:3306/jdbc_project01";
    static String password = "Sky@2025Cloud!";
    static String username = "root";

    public static Statement getInstance() {
        try {
            Connection connection = DriverManager.getConnection(url, username, password);
            Statement statement = connection.createStatement();

            return statement;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public static Connection getConnection () {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }
}

