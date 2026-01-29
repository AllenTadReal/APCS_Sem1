import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
	Scanner yes = new Scanner(System.in);
	System.out.println("Enter a word.");
	String lesgo = yes.nextLine();
	System.out.println("Letter by letter: ");
	for(int i = 0; i < lesgo.length(); i++){
		System.out.println(i + ". " + lesgo.substring(i, i + 1));
	}

		
	}
}
