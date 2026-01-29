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
		boolean big = (random < fidyfidy);
		boolean small = (random > fidyfidy);
		
		
		if (yes) {
			System.out.println("WOW how did you get that right? Congratulations for winning");
		}
		else if(big)
		{ 
			System.out.println("Your number was larger than the number. The number was " + random);
		}
		else if(small)
		{
			System.out.println("Your number was smaller than the number. The number was " + random);
		}
	}
}
