package Model;

public class User {
	
	
	
	
	//user personal details 
	
	String userName ;
	
	String userPassword ;
	
	String userBankName ;
	
	String phoneNumber;
	
	
	

	//user Account details
	
	
	double userAccountNumber;
	
	double userAccoutBalnce ;
	
	String userAccoutType ;
	
	
	public User(String userName, String userPassword, String userBankName, String phoneNumber, double userAccountNumber,
			double userAccoutBalnce, String userAccoutType) {
		super();
		this.userName = userName;
		this.userPassword = userPassword;
		this.userBankName = userBankName;
		this.phoneNumber = phoneNumber;
		this.userAccountNumber = userAccountNumber;
		this.userAccoutBalnce = userAccoutBalnce;
		this.userAccoutType = userAccoutType;
	}


	public User() {
		super();
		// TODO Auto-generated constructor stub
	}


	public String getUserName() {
		return userName;
	}


	public void setUserName(String userName) {
		this.userName = userName;
	}


	public String getUserPassword() {
		return userPassword;
	}


	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}


	public String getUserBankName() {
		return userBankName;
	}


	public void setUserBankName(String userBankName) {
		this.userBankName = userBankName;
	}


	public String getPhoneNumber() {
		return phoneNumber;
	}


	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}


	public double getUserAccountNumber() {
		return userAccountNumber;
	}


	public void setUserAccountNumber(double userAccountNumber) {
		this.userAccountNumber = userAccountNumber;
	}


	public double getUserAccoutBalnce() {
		return userAccoutBalnce;
	}


	public void setUserAccoutBalnce(double userAccoutBalnce) {
		this.userAccoutBalnce = userAccoutBalnce;
	}


	public String getUserAccoutType() {
		return userAccoutType;
	}


	public void setUserAccoutType(String userAccoutType) {
		this.userAccoutType = userAccoutType;
	}


	@Override
	public String toString() {
		return "User [userName=" + userName + ", userPassword=" + userPassword + ", userBankName=" + userBankName
				+ ", phoneNumber=" + phoneNumber + ", userAccountNumber=" + userAccountNumber + ", userAccoutBalnce="
				+ userAccoutBalnce + ", userAccoutType=" + userAccoutType + "]";
	}
	
	
	
	
	
	
	
	
	
	
	

}
