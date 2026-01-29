
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Please select select your first number: ");
		int fourtyone = sc.nextInt();
		
		System.out.println(" ");
		
		System.out.println("Please select select your second number: ");
		int sixseven = sc.nextInt();
		boolean sixtyone = fourtyone != sixseven;
		boolean twentyone = fourtyone == sixseven;
		
		System.out.println(" ");
		
		System.out.println("Your first number is " + fourtyone);
		System.out.println("Your second number is " + sixseven);
		
		if(sixtyone) {
			System.out.println("The variables are different");
			
		}
		
		if(twentyone){
			System.out.println("The variables are the same");  
		}
	}
}
