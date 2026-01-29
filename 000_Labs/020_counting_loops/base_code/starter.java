
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("What is your name?");
		String name = sc.nextLine();
		
		System.out.print("Please enter an integer: ");
		int x = sc.nextInt();
		
		
		int y = 0;
		while(y < x){
				if(y == x){
					break;
				}
				System.out.println(y + ". " + name);
				y++;
				
				
		}
		
		
		



		
	}
}
