import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Would you like to be a Wizard, Warrior, Rogue?");
		String a = sc.nextLine(); 
		
		boolean rogue = a.equals("rogue");
		boolean Rogue = a.equals("Rogue");
		boolean wizard = a.equals("wizard");
		boolean Wizard = a.equals("Wizard");
		boolean warrior = a.equals("warrior");
		boolean Warrior = a.equals("Warrior");
		
		if(rogue || Rogue){
			System.out.println("You've chosen the Rogue! How cunning!");
		}
		else if(wizard || Wizard)
		{
			System.out.println("You've chosen the Wizard! Excelsior!");
		}
		else if(Warrior || warrior)
		{	
			System.out.println("You've chosen the Warrior! For Honor!");
		}
		else
		{
			System.out.println("You've decided not to chose a role. Please rerun the program.");
		}
			
			
	}
}
