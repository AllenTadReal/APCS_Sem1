package pkg;
import java.util.*;

public class BankAccount {
	// -------GLOBAL VARIABLES-------
	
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
		
		public String getOwner(){
			return owner;
		}
		
		public void setOwner(String a){
			owner = a;
		}
		
		public double getBalance(){
			return balance;
		}
		
		public boolean closeAccount(){
			System.out.println("Account closed for " + owner);
			isActive = false;
			return isActive;
		}
		
		public void deposit(double a){
			if(isActive == false){
				System.out.println("Account is closed. Cannot deposit.");
			}
			else{
			balance = balance + a;
			System.out.println("Deposited " + a);
			}
		}
		
		public void withdraw(double a){
			if(a > balance){
				System.out.println("Insufficient funds!");
				
			}
			else if(isActive == false){
				System.out.println("Account is closed. Cannot deposit.");
				
			}
			else{
				balance = balance - a;
				System.out.println("Withdrew " + a);
			}
			
		}

}