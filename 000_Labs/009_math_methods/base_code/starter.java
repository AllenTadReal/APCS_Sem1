

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		
		Math.max(13 - 6 * 11, 30 % 7 * (-2));
		System.out.println("Maximum = " + Math.max(13 - 6 * 11, 30 % 7 * (-2)));
		
		Math.sqrt(3 * 8 + 31 % 7);
		System.out.println("Square Root = " + Math.sqrt(3 * 8 + 31 % 7));
		
		Math.pow(37 / 3, 35 % 21);
		System.out.println("Power = " + Math.pow(37 / 3, 35 % 21));
		
		Math.max(Math.pow(2,14%3), Math.sqrt( 2*6));
		System.out.println("Max = " + Math.max(Math.pow(2,14%3), Math.sqrt( 2*6)));
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("");
		System.out.println("--------------------------------");
		System.out.println("");
		
		System.out.println("Please select two numbers");
		double x = sc.nextDouble();
		double y = sc.nextDouble();
		
		Math.max(x,y);
		System.out.println("Max = " + Math.max(x,y));
		
		Math.sqrt(y);
		System.out.println("Square Root = " + Math.sqrt(y));
		
		Math.pow(x,y);
		System.out.println("Power = " + Math.pow(x,y));
	}
}
