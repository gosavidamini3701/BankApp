package Services;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import ExceptionsHandling.InvalidChoiceException;
import Model.User;
import Utilities.JDBCConnection;

public class Operations {
	
	
	
	static Scanner sc = new Scanner (System.in);
	
	
	public  void showMainMenu() throws InvalidChoiceException, SQLException
	{
		   
		         //1.log in 
				//2.check balance
				//3.create account 
				//4.do transactions
		
		     System.out.println("WelCome To Bank App ! ");
		     
		     System.out.println("=====================================================================================");
		     
		     System.out.println("1.Log In ");
		     
		     System.out.println("2.Check balance");
		     
		     System.out.println("3.create Account");
		     
		     System.out.println("4.Bank Transactions");
		     
		     
		     System.out.println("=====================================================================================");
		     
		     
		     System.out.println("Enter your Selection  : ");
		     
		     int s = sc.nextInt();
		     
		     System.out.println("=====================================================================================");
		     
		     Operations operation = new Operations();
		     
		     switch ( s )
		     {
		           case 1 : 
		    	 
		    	       operation.userlogIn();
		    	 
		    	       break ;
		    	 
		           case 2 :
		        	   
		        	   operation.checkBalance();
		        	   
		        	   break ;
		        	   
                   case 3 :
		        	   
		        	   operation.createAccout();
		        	   
		        	   break ;
		        	   
		        	   
                    case 4 :
		        	   
		        	   operation.bankTransactions();
		        	   
		        	   break ;
		    	 
		        	   
                    default :
                    	
                    	throw new InvalidChoiceException("InValid Selection !");
		    	 

		    	 
		     
		     }
		     
		     
		     
		
	}

	
	
	private void userlogIn() throws InvalidChoiceException, SQLException {
    
		
		System.out.println("Enter your Account Number : ");
		
		int userAccountNumber = sc.nextInt();
		
		sc.nextLine(); 

		System.out.println("Enter your Name : ");
		
		String userName = sc.nextLine(); 
		
		
		Authentication authentication  = new Authentication ();
		
		if(authentication.isValidUser(userName,userAccountNumber))
			
		{
			
			  if(authentication.authenticateUser(userName,userAccountNumber)) {
				       
				      System.out.println("Log In Sucessfull ! ");
				      
				      FetchUserData  fetchUserData = new FetchUserData();
				      
				       int userId =  fetchUserData.getUserId( userName , userAccountNumber );
				      
				      
				       User user =   fetchUserData.getUserById(userId);
				        
				       
				       showAfterLoginMenu(user);
				       
				     
				     
				   
			  }
		}
		
		
          
		
	}

	

	private void showAfterLoginMenu(User user) throws InvalidChoiceException {
   
		
		
	     
	     System.out.println("=====================================================================================");
	     


	     
	     System.out.println("1.Check balance");
	     
	    
	     System.out.println("2.Bank Transactions");
	     
	     
	     System.out.println("3.Update Profile ");
	     
	     
	     System.out.println("3.Logout ");
	     
	     
	     
	     System.out.println("=====================================================================================");
	     
	     
	     System.out.println("Enter your Selection  : ");
	     
	     int s = sc.nextInt();
	     
	     System.out.println("=====================================================================================");
	     
	     
	     Operations operation = new Operations();
	     
	     switch ( s )
	     {
	           case 1 : 
	    	 
	    	       double accountBalance = operation.getAccountBalance(user.getUserAccountNumber());
	    	       
	    	       System.out.println(" Your Current Account Balance is : " + accountBalance );
	    	       
	    	       break ;
	    	 
	           case 2 :
	        	   
	        	   operation.showTransactionMenu(user);
	        	   
	        	   break ;
	        	   
              case 3 :
	        	   
	        	   operation.showUpdateProfileMenu(user);
	        	   
	        	   break ;
	        	   
	        	   
               case 4 :
	        	   
	        	   if(user != null)
	        	   {
	        		    user = null ;
	        	   }
	        	   else {
	        		   
	        		   System.out.println("Already Logged Out ");
	        	   }
	        	   
	        	   break ;
	    	 
	        	   
               default :
               	
               	throw new InvalidChoiceException("InValid Selection !");
	    	 

	    	 
	     
	     }
	     
         
		
	}
	
	

	private void showUpdateProfileMenu(User user) {
		// TODO Auto-generated method stub
		
	}

	private void showTransactionMenu(User user) {
		// TODO Auto-generated method stub
		
	}

	private double getAccountBalance(double userAccountNumber) {
		
		
		return 0.0;


		
	}

	private void bankTransactions() {
		
		
		
	}

	private void createAccout() {
		
		
	}

	private void checkBalance() {
		
		
		
	}

}
