package org.example;

import config.DBConfig;

import java.sql.SQLException;
import java.sql.Statement;

public class UpdateExample {
    public static void main(String[] args) {
        String sql = """
                UPDATE employee SET sal = 90000 where id = 1
                """;

        Statement statement = DBConfig.getInstance();

        try{
            int row = statement.executeUpdate(sql);//impacted row mil jaayenge.

            if(row>0){
                System.out.println("Employee Updated");
            }else{
                System.out.println("Employee not found");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
