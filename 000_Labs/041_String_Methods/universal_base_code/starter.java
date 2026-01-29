import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner why = new Scanner(System.in);
		System.out.println("Enter a first name and last name with a space in the middle.");
		String bruh = why.nextLine();
		if(bruh.indexOf(" ") == -1){
			System.out.println("You didn't enter a space!");
		}
		else{
			System.out.println("The last name is" + bruh.substring(bruh.indexOf(" ")));
		}

		
	}
}
