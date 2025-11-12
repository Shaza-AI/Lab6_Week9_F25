package application;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    
    public static Connection connect() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/week9_Lab6_F25",
                "root",
                "Mysql7991*"
        ); 
        
        
    }
    
}