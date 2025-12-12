package Utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnection {

    private static Connection connection;

    public static Connection getConnection() {

        if (connection != null) {
            return connection;
        }

        String url = "jdbc:mysql://localhost:3306/BankDB";

        String username = "root";
        String password = "rkgosavi";

        try {
        	
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            connection = DriverManager.getConnection(url, username, password);
            
            System.out.println("Connection Established Successfully!");
            
            
        } catch (ClassNotFoundException e) {
        	
            
            e.printStackTrace();
            
            
        } catch (SQLException e) {
        	
            
            e.printStackTrace();
            
        }

        return connection;
    }
}
