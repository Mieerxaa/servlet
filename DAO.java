package Auth;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DAO {
	private String url = "jdbc:mysql://127.0.0.1:3306/miniWebProject";
	private String dbUser = "root";
    private String dbPass = ""; 
    
    public boolean insertData(UserBean userBean) {
    	
    	String sql = "INSERT INTO userDB (username, password) VALUES (?, ?)";
    					
    	
    	try {
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		try(Connection conn = DriverManager.getConnection(url,dbUser,dbPass);PreparedStatement ps = conn.prepareStatement(sql)){
    			ps.setString(1, userBean.getUsername());
    			ps.setString(2, userBean.getPassword());
    			
    			int result = ps.executeUpdate();
    			return result>0;
    			
    		}
    	}catch(Exception e) {
    		System.out.println("Error: "+ e.getMessage());
    		return false;
    	}
    }
    
    public boolean alreadyExist(String username) {
    	String sql = "select * from userDB where username = ?";
    	
    	try {
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		try(Connection conn = DriverManager.getConnection(url,dbUser,dbPass); PreparedStatement ps = conn.prepareStatement(sql)){
    			ps.setString(1, username);
    			
    			try(ResultSet rs = ps.executeQuery()){
    				return rs.next();
    			}
    		}
    		
    	}catch(Exception e) {
    		System.out.println("Error: "+ e.getMessage());
    	}
    	
    	return false;
    }

    public boolean checkValid(String username, String pass1) {
    	String sql = "select * from userDB where username = ? and password = ?";
    	
    	try {
    		Class.forName("com.mysql.cj.jdbc.Driver");
    		
    		try(Connection conn = DriverManager.getConnection(url,dbUser,dbPass); PreparedStatement ps = conn.prepareStatement(sql)){
    			ps.setString(1, username);
    			ps.setString(2, pass1);
    			
    			try(ResultSet rs = ps.executeQuery()){
    				return rs.next(); //found in database
    			}
    		}
    	}catch(Exception e) {
    		System.out.println("Error: "+ e.getMessage());
    		return false; //not found in database
    	}
	}
}
