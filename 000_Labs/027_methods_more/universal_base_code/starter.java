import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Welcome to the Allen ATM!");
		System.out.println("We're going to create a bank account! What info do we know?");
		System.out.println("1 - Nothing");
		System.out.println("2 - Owner");
		System.out.println("3 - Owner and Initial Deposit");
		int decision1 = sc.nextInt();
		
		if(decision1 == 1){
			System.out.println("");
			System.out.println("Account successfully created!");
			System.out.println("");
			BankAccount one = new BankAccount();
			one.displayAccountInfo();
			System.out.println("");
			
			System.out.println("Would you like to check your balance of this account? (yes/no)");
			sc.nextLine();
			String decision2 = sc.nextLine();
			
			
			if(decision2.equals("yes") || decision2.equals("Yes")){
				one.checkBalance();
			}
			else if(decision2.equals("no") || decision2.equals("No")){
				System.out.println("Great! No balance checked.");
			}
			else{
				System.out.println("You don't like to listen to instructions >:( ");
			}
			System.out.println("");
			System.out.println("Thank you for coming to the Allen ATM!");
		}
		else if(decision1 == 2){
			System.out.println("What is the name of the owner of this bank account?");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.println("");
			BankAccount two = new BankAccount(name);
			two.displayAccountInfo();
			System.out.println("");
			
			System.out.println("Would you like to check your balance of this account? (yes/no)");
			String decision3 = sc.nextLine();
			
			
			if(decision3.equals("yes") || decision3.equals("Yes")){
				two.checkBalance();
			}
			else if(decision3.equals("no") || decision3.equals("No")){
				System.out.println("Great! No balance checked.");
			}
			else{
				System.out.println("You don't like to listen to instructions >:( ");
			}
			System.out.println("");
			System.out.println("Thank you for coming to the Allen ATM!");
		}
		else if(decision1 == 3){
			System.out.println("What is the name of the owner of this bank account?");
			sc.nextLine();
			String name2 = sc.nextLine();
			System.out.println("How much are you initally depositing into this account?");
			double initialBalance = sc.nextDouble();
			System.out.println("");
			
			BankAccount three = new BankAccount(name2, initialBalance);
			three.displayAccountInfo();
			System.out.println("");
			
			System.out.println("Would you like to check your balance of this account? (yes/no)");
			sc.nextLine();
			String decision4 = sc.nextLine();
			
			if(decision4.equals("yes") || decision4.equals("Yes")){
				three.checkBalance();
			}
			else if(decision4.equals("no") || decision4.equals("No")){
				System.out.println("Great! No balance checked.");
			}
			else{
				System.out.println("You don't like to listen to instructions >:( ");
			}
			System.out.println("");
			System.out.println("Thank you for coming to the Allen ATM!");
		}
		else{
			System.out.println("");
			System.out.println("Account unsuccesfully created!");
		}
		
	}
}
