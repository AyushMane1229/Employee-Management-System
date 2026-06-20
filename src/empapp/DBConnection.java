package empapp;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    static Connection con;
    public static Connection createDBConnection(){
        try{
            //load driver
           // Class.forName("com.mysql.jdbc.Driver"); (In modern JDBC, you usually don’t need Class.forName() at all. The driver is automatically loaded.)
            //get connection
            String  url="jdbc:mysql://localhost:3306/employeedb";
            String username="root";
            String password="admin";
            con=DriverManager.getConnection(url,username,password);
        }catch (Exception ex){
            ex.printStackTrace();
        }
         return con;
    }
}
