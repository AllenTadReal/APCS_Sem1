package pkg;
import java.util.*;

public class BankAccount {
	
	private String owner;
	private int number;
	private double balance;
	private boolean isActive;
	private static int NextAccountNumber = (int)(Math.random() * (1000 - 50) + 50);
	


	// -------CONSTRUCTORS-------
	
	public BankAccount(){
		owner = "Unkown";
		number = NextAccountNumber;
		balance = 0.0;
		isActive = true;
		NextAccountNumber++;
	}
	
	public BankAccount(String o){
		owner = o;
		number = NextAccountNumber;
		balance = 0.0;
		isActive = true;
		NextAccountNumber++;
	}
	
	public BankAccount(String o, double b){
		owner = o;
		number = NextAccountNumber;
		balance = b;
		isActive = true;
		NextAccountNumber++;
	}
	
	

	// -------METHODS-------

		public void displayAccountInfo(){
		System.out.println("--- Account Info ---");
		System.out.println("Owner: " + owner);
		System.out.println("Account Number: " + number);
		System.out.println("Balance: $" + balance);
		if(isActive){
			System.out.println("Status: Active");
		}
		else{
			System.out.println("Status: Inactive");	
		}
		
		}
		
		public void checkBalance(){
			System.out.println("Current Account Balance: " + balance);
		}

}