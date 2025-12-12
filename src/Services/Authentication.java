package Services;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import Model.Bank;
import Model.User;
import Utilities.JDBCConnection;

public class Authentication {
	

      Scanner  sc  = new Scanner (System.in);
      
      
      
      public static boolean isValidBank(User user)
      {
    	  
    	  System.out.println("You are in Authentication !");
    	  
    	  return false ;
      }
      
      
      
      
      public static boolean aithenticateUser(User user)
      {
           return false ;
      }
      
      
      public static boolean aithenticateBank(Bank bank)
      {
           return false ;
      }
      
      

		public boolean isValidUser(String userName, int userAccountNumber) {
	
			
			
	        if(userName != null && userAccountNumber != 0 )
	        {
	        	    System.out.println("User is valid ! ");
	        	    return true ;
	        }
			
			return false;
		}




		public boolean authenticateUser(String userName, int userAccountNumber) throws SQLException {
            
			Connection connection = JDBCConnection.getConnection();
			
			System.out.println("Enter you password : ");
			
			String userPassword = sc.nextLine(); 
			
			
			
			
			User user = FetchUserData.getUserByNameAndAccountNumber(userName,userAccountNumber);
			
			
			System.out.println(user.toString());
			
			
			String actualPassword =  user.getUserPassword();
			
			
			System.out.println("Actual password is " +actualPassword );
					
			
			if( userPassword.equals(actualPassword) ) return true ;
			

			return false;
			
			
		}
	      
      
      


}
