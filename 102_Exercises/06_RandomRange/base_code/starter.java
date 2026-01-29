

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter two numbers to create a range for your random number");
		System.out.print("Please enter an integer:");
		int int1 = sc.nextInt();
		System.out.println("");
		System.out.print("Please enter another integer (bigger than the first one): ");
		int int2 = sc.nextInt();
		
		if(int2 < int1){
			System.out.println("Your second number is smaller than the first one. Please reselect a second number: ");
			int2 = sc.nextInt();
		}
		System.out.println("");
		System.out.println("Your range is " + int1 + " to " + int2);
		
		int int3 = (int)(Math.random() * (int2 - int1) + int1 );
		int int4 = (int)(Math.random() * (int2 - int1) + int1 );
		int int5 = (int)(Math.random() * (int2 - int1) + int1 );
		int int6 = (int)(Math.random() * (int2 - int1) + int1 );
		int int7 = (int)(Math.random() * (int2 - int1) + int1 );
		System.out.println("Here are 5 numbers generated in that range.");
		System.out.println(int3 + ", " + int4 + ", " + int5 + ", " + int6 + ", " + int7);
	}
}
