import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionExample {
    private static final String URL="jdbc:mysql://localhost:3306/Spark_6";
    private static final String USERNAME="root";
    private static final String PASSWORD="Sky@2025Cloud!";
    public static void main(String[] args) {
        try{
            //Class.forName("com.mysql.cj.jdbc.Driver");// java 1.7 se pahle use hota tha.
            Connection con = DriverManager.getConnection(URL,USERNAME,PASSWORD);

            System.out.println("Database connected successfully");
            con.close();
        }

        /*catch(ClassNotFoundException e)
        {
            System.out.println("MYSQL driver not found");
            e.printStackTrace();
        }
        catch(SQLException e)
        {
            System.out.println("Database connection error");
            e.printStackTrace();
        }*/
        catch(Exception e)
        {
            e.printStackTrace();
        }

    }
}
