package org.example;

import config.DBConfig;

import java.sql.SQLException;
import java.sql.Statement;

public class DeleteExample {
    public static void main(String[] args) {
        String sql = """
                DELETE FROM employee where id = 12
                """;

        try{
            Statement statement = DBConfig.getInstance();
            int row = statement.executeUpdate(sql);

            if (row>0){
                System.out.println("Row Deleted");
            }else{
                System.out.println("Row not found");
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
    }
}
