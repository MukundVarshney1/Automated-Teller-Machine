package BankManagementSystem;

import java.sql.*;

public class DBConnection {
    public Connection c;
    public Statement s;
    
    public DBConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/atm";
            String username = "root";
            String password = "Mukund@95";
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(url, username, password);
            s = c.createStatement();
        } catch (Exception e) {
            System.out.println("Database Connection Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public void close() {
        try {
            if (s != null) s.close();
            if (c != null) c.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}