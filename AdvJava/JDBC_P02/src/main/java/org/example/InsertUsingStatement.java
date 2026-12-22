package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertUsingStatement {
    public static void main(String[] args) {
        String url="jdbc:mysql://localhost:3306/Spark_6";
        String password = "Sky@2025Cloud!";
        String username = "root";

        String sql = """
                INSERT INTO employee
                VALUES (12, 'Arman', 'Support', 40000)
                 """;

        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            Statement statement = connection.createStatement();
            int row = statement.executeUpdate(sql);
            System.out.println(row + "Row Inserted");

        }catch(SQLException ex){
            throw new RuntimeException(ex);
        }
    }
}
