
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner (System.in);
		
		int random = (int)(Math.random() * 1001);
		
		System.out.print("Please choose a number 1-1000: ");
		int fidyfidy = sc.nextInt();
		
		System.out.println("");
		
		boolean yes = (random == fidyfidy);
		boolean no = (random != fidyfidy);
		
		if (yes) {
			System.out.println("WOW how did you get that right? Congratulations for winning");
		}
		else
		{ System.out.println("Sorry, that is not the number. The number was: " + random);
		}
	}
}
