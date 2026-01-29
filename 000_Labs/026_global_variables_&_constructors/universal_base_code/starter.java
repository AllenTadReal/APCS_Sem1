import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		
		BankAccount x = new BankAccount();
		
		BankAccount Mike = new BankAccount("Mike Ehramantrout");
		
		BankAccount Jesse = new BankAccount("Jesse Pinkman");

		BankAccount Gus = new BankAccount("Gustavo Fring", 32000.50);
		
		BankAccount Tuco = new BankAccount("Tuco Salamanca", 20000.50);
		
		x.printBankDetails();
		Mike.printBankDetails();
		Jesse.printBankDetails();
		Gus.printBankDetails();
		Tuco.printBankDetails();
	}
}
