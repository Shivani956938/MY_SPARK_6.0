package org.example;

import com.mysql.cj.protocol.Resultset;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ReadExample {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/Spark_6";
        String password = "Sky@2025Cloud!";
        String username = "root";

        String sql = "SELECT * FROM employee";

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while(resultSet.next()){
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String dep = resultSet.getString("dep");
                double sal = resultSet.getDouble("sal");

                System.out.println(
                        id + "|" + name + "|" + dep + "|" + sal
                );
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
