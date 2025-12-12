package Services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mysql.cj.xdevapi.PreparableStatement;

import Model.User;
import Utilities.JDBCConnection;

public class FetchUserData {
	
	
	static Connection connection = JDBCConnection.getConnection();
	
	
	public  int getUserId (String userName , int accountNumber ) 
	{
		return 0 ;
	}
	
	
	public int getAccountNumber(String userName ,int userId )
	{
		return 0 ;
	}
	
	
	


	public User getUserById(int userId) {
       
		User user = new User();
		
		String sql = "SELECT * FROM User WHERE userId = ? ;" ;
		
         
		try {
			
			PreparedStatement ps = connection.prepareStatement(sql);
			
			ps.setInt(1, userId);
			
			 ResultSet rs = ps.executeQuery() ;
			 
             while(rs.next())
             {
      
            	user.setUserName( rs.getString("userName"));
            	
            	System.out.println(" User From DB : "+rs.getString("userName"));
            	
            	user.setUserPassword(rs.getString("userPassword"));
            	
            	user.setUserBankName(rs.getString("userBankName"));
            	
            	user.setUserAccoutType(rs.getString("userAccountType"));
            	
            	user.setUserAccountNumber(rs.getInt("userAccountNumber"));
            	
            	user.setPhoneNumber(rs.getString("userPhoneNumber"));
            	
            	user.setUserAccoutBalnce(rs.getDouble("userAccountBalance"));
            	

             }

			
		} catch (SQLException e) {
			

			e.printStackTrace();
		}
		
		return user;
	}


	public static User getUserByNameAndAccountNumber(String userName, int userAccountNumber) throws SQLException {

		
		User user = new User();
		
		
		

		String sql = " SELECT * FROM User where userName = ? and userAccountNumber = ? ;";
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		ps.setString(1,userName);
		ps.setInt(2,userAccountNumber);
		
		ResultSet rs = ps.executeQuery() ;
		
		 if(rs.next())
         {
  
        	user.setUserName( rs.getString("userName"));
        	
        	user.setUserPassword(rs.getString("userPassword"));
        	
        	user.setUserBankName(rs.getString("userBankName"));
        	
        	user.setUserAccoutType(rs.getString("userAccountType"));
        	
        	user.setUserAccountNumber(rs.getInt("userAccountNumber"));
        	
        	user.setPhoneNumber(rs.getString("userPhoneNumber"));
        	
        	user.setUserAccoutBalnce(rs.getDouble("userAccountBalance"));
        	

         }
		 else {
			 
			 System.out.println("User Doesn't Exists ! ");
		 }
		
		
		System.out.println(" User From DB : "+rs.getString("userName"));
		return user;
	}
	
	
	

}
