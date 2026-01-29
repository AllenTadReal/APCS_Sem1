
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		
		int zam = (int)(Math.random() * 10);
		System.out.println("A number between 0-9: " + zam);
		
		int maz = (int)(Math.random() * 101);
		System.out.println("A number between 1-100: " + maz);
		
		double grus = (Math.random() * 1 + 2.5);
		System.out.println("A double between 2.5-3.5: " + grus);
		
		double surg = (Math.random() * 575 + 14);
		System.out.println("A double between 14-589: " + surg);
	}
}
