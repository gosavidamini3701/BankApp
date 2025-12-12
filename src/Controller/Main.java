package Controller;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

import ExceptionsHandling.InvalidChoiceException;
import Services.Operations;
import Utilities.JDBCConnection;

public class Main {
	
	static Scanner sc = new Scanner (System.in);

	public static void main(String[] args) throws SQLException {

     
		boolean  stay = true ;
		
		Operations operation = new Operations();
		
		
		while(stay)
		{
			 
			try {
				
				operation.showMainMenu();
				
			} catch (InvalidChoiceException e) {

				e.printStackTrace();
			}
			
			System.out.println(" Do you want to continue ? \n Yes : 1 \t No : 0  ");
			
			int ch = sc.nextInt();
			
			stay =  ( ch == 0 )? false : true ;
			
			   
		}
		
		
		System.out.println("Thank you ! ");
		
		
		
		

	}

}
