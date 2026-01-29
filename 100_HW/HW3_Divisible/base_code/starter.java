
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Please input a number: ");
		int x = sc.nextInt();
		
		System.out.print("Please input another number: ");
		int y = sc.nextInt();
		
		System.out.println("");
		
		boolean b1 = x%2 == 0;
		boolean b2 = x%3 == 0;
		boolean b3 = x%4 == 0;
		boolean b4 = x%5 == 0;
		
		boolean b11 = x%2 != 0;
		boolean b22 = x%3 != 0;
		boolean b33 = x%4 != 0;
		boolean b44 = x%5 != 0;
		
		boolean b5 = y%2 == 0;
		boolean b6 = y%3 == 0;
		boolean b7 = y%4 == 0;
		boolean b8 = y%5 == 0;
		
		boolean b55 = y%2 != 0;
		boolean b66 = y%3 != 0;
		boolean b77 = y%4 != 0;
		boolean b88 = y%5 != 0;
		
		boolean a1 = x%2 == 0;
		boolean a11 = x%2 != 0;
		
		boolean a2 = y%2 == 0;
		boolean a22 = y%2 != 0;
		
		if(a1){
			System.out.println(x + " is an even number!");
		}
		else if(a11)
		{
			System.out.println(x + " is an odd number!");
		}
		
		if(a2){
			System.out.println(y + " is an even number!");
		}
		else if(a22)
		{
			System.out.println(y + " is an odd number!");
		}
		 
		 System.out.println("");
		 
		if(b1){
			System.out.println(x + " is divisible by 2!");
		}
		else if(b11)
		{
			System.out.println(x + " is not divisible by 2!");
		}
		
		if(b2){
			System.out.println(x + " is divisible by 3!");
		}
		else if(b22)
		{
			System.out.println(x + " is not divisible by 3!");
		}
		if(b3){
			System.out.println(x + " is divisible by 4!");
		}
		else if(b33)
		{
			System.out.println(x + " is not divisible by 4!");
		}
		if(b4){
			System.out.println(x + " is divisible by 5!");
		}
		else if(b44)
		{
			System.out.println(x + " is not divisible by 5!");
		}
		
		
		System.out.println("");
		
		
		if(b5){
			System.out.println(y + " is divisible by 2!");
		}
		else if(b55)
		{
			System.out.println(y + " is not divisible by 2!");
		}
		
		if(b6){
			System.out.println(y + " is divisible by 3!");
		}
		else if(b66)
		{
			System.out.println(y + " is not divisible by 3!");
		}
		if(b7){
			System.out.println(y + " is divisible by 4!");
		}
		else if(b77)
		{
			System.out.println(y + " is not divisible by 4!");
		}
		if(b8){
			System.out.println(y + " is divisible by 5!");
		}
		else if(b88)
		{
			System.out.println(y + " is not divisible by 5!");
		}
		
	}
}
