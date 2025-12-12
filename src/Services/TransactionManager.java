package Services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ExceptionsHandling.BadAmountException;
import ExceptionsHandling.BadUserException;
import ExceptionsHandling.MinimumBalanceException;
import Model.User;
import Utilities.JDBCConnection;

public class TransactionManager {
	
	
	//Synchronization to be implemented 
	
	Connection connection = JDBCConnection.getConnection();
	
	public double deposit(int amount, User user) throws SQLException, BadUserException, BadAmountException {

	    if (user == null) {
	    	
	        throw new BadUserException("User details are null!");
	        
	    }

	    if (amount <= 0) {
	    	
	        throw new BadAmountException("Please enter a valid amount!");
	        
	    }

	    double userBalance = user.getUserAccoutBalnce();
	    
	    double newBal = userBalance + amount;
	    

	    
	    String sql = "UPDATE User "
	               + "SET userAccountBalance = ? "
	               + "WHERE userAccountNumber = ?";

	    PreparedStatement ps = connection.prepareStatement(sql);
	    ps.setDouble(1, newBal);
	    ps.setDouble(2, user.getUserAccountNumber());

	    int updated = ps.executeUpdate();

	    if (updated == 0) {
	    	
	        throw new SQLException("Transaction failed — deposit not completed.");
	        
	    }

	    return newBal;
	    
	}

	
	public double withdraw(int amount, User user)  throws SQLException, BadUserException, MinimumBalanceException {

	    if (user == null) {
	    	
	        throw new BadUserException("User details are null!");
	        
	    }

	    double userBalance = user.getUserAccoutBalnce();
	    
	    int minimumBal = 0;

	   
	    if (userBalance < amount + minimumBal) {
	    	
	        throw new MinimumBalanceException("Please maintain minimum balance!");
	        
	    }

	    double newBal = userBalance - amount;

	    
	    String sql = "UPDATE User"
	               + "SET userAccountBalance = ? "
	               + "WHERE userAccountNumber = ?";

	    PreparedStatement ps = connection.prepareStatement(sql);
	    
	    ps.setDouble(1, newBal);
	    
	    ps.setDouble(2, user.getUserAccountNumber());

	    int updated = ps.executeUpdate();
	    

	    if (updated == 0) {
	    	
	        throw new SQLException("Transaction failed — no rows updated.");
	        
	    }

	    
	    return newBal;
	    
	    
	}

	
	public  double checkBal( double userAccountNumber ) throws SQLException
	{
		
		
		String sql = "select userAccountBalance  from bankdb where userAccountNumber =? ;";
		
		PreparedStatement ps = connection.prepareStatement(sql);
		
		
		ps.setDouble(1, userAccountNumber);
		
		
		
		return 0.0 ;
	}
	
	
	

}
