

import java.util.Scanner;

class starter {
	
	public static String toString(String a){
		return a;
	}
	public static String toStringCombined(String a, String b){
		return a + " " + b;
	}
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Write a sentence!");
		String line1 = sc.nextLine();
		System.out.println("Write a sentence!");
		String line2 = sc.nextLine();
		System.out.println("This is using the methods!");
		
		System.out.println(toString(line1));
		System.out.println(toStringCombined(line1, line2));
		
		



		
	}
}
