
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Please enter a number from 1-1000: ");
		int x = sc.nextInt();
		System.out.println(" ");
		
		int y = (int)(Math.random() * (1001-1) + 1);
		
		if(x == y){
		    System.out.println("Woo Hoo! Congratulations you got it!");
		}
		while(x != y){
			
			if (x > y){
                System.out.print("Your number is too high, try again: ");
                x = sc.nextInt();
            } 
            else if (x < y)
            {
                System.out.print("Your number is too low, try again: ");
                x = sc.nextInt();
            } 
            if(x == y){
            	System.out.println("Woo Hoo! Congratulations you got it!");
            }



		
	
	
	}
	
	}
}
