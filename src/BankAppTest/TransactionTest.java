package BankAppTest;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.SQLException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import ExceptionsHandling.BadAmountException;
import ExceptionsHandling.BadUserException;
import Model.User;
import Services.TransactionManager;

public class TransactionTest {
	
	TransactionManager transactionManager ;

	@BeforeEach
	public void setUp() {
		
	 transactionManager = new TransactionManager();
		
		
	}
	
	
	@DisplayName("Testing Deposit Method .")
	@Test
	public void depositeTest() throws SQLException, BadUserException, BadAmountException
	{
		 
		User user = new User();
		
		user.setUserName("Damini Gosavi");
		user.setPhoneNumber("7498743315");
		user.setUserAccountNumber(456373823);
		user.setUserAccoutBalnce(890);
		
		//double  result = transactionManager.deposit(-89, user);
		
		//assertEquals(892,result);
		
		assertThrows(
		        BadAmountException.class,
		        () -> transactionManager.deposit(0, user)
		    );
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
