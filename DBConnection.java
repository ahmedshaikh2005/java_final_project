package project;
import java.sql.*;

public class DBConnection {
    private Connection conn;
    
    public DBConnection() 
    {
        String url = "jdbc:sqlserver://DESKTOP-PTT722A\\SQLEXPRESS;databaseName=StudentDB;integratedSecurity=true;trustServerCertificate=true";
        
        try {
            conn = DriverManager.getConnection(url);
            System.out.println("Connected to StudentDB");
           
        } catch (SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }
    }
    
   
    public Connection getConnection()
    { 
    	return conn;
    	}
    
    public boolean isConnected()
    {
        try
        {
            return conn != null && !conn.isClosed();
        } 
        catch (SQLException e) {
            return false;
        }
    }
    
    public void close() {
        try {
            if (conn != null) conn.close();
        } catch (SQLException e) {}
    }
}