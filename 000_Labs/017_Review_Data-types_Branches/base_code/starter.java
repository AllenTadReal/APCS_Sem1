
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("What is your name?");
		String name = sc.nextLine();
		
		System.out.println("What is your title? Ex: Slayer of Dragons");
		String title = sc.nextLine();
		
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
			System.out.println("You've decided not to chose a role.");
		}
		
		System.out.println("You have 20 skill points to spend in the following: Strength, Dexterity, Intelligence, and Charisma. Spend them wisely.");
		
		System.out.println("Strength (1-10): ");
		int strength = sc.nextInt();
		if(strength > 10){
			System.out.println("Please input a smaller value. Strength (1-10): ");
			strength = sc.nextInt();
		}
		int remain1 = 20 - strength;
		System.out.println("You have " + remain1 + " left to spend");
		
		System.out.println("Dexterity (1-10): ");
		int dexterity = sc.nextInt();
		if(dexterity > 10){
			System.out.println("Please input a smaller value. Dexterity (1-10): ");
			dexterity = sc.nextInt();
		}
		int remain2 = remain1 - dexterity;
		System.out.println("You have " + remain2 + " left to spend");
		
		System.out.println("Intelligence (1-10): ");
		int intelligence = sc.nextInt();
		if(intelligence > 10 || intelligence > remain2){
			System.out.println("Please input a smaller value. Intelligence (1-10): ");
			intelligence = sc.nextInt();
		}
		int remain3 = remain2 - intelligence;
		System.out.println("You have " + remain3 + " left to spend");
		
		System.out.println("Charisma (1-10): ");
		int charisma = sc.nextInt();
		if(charisma > 10 || charisma > remain3){
			System.out.println("Please input a smaller value. Charisma (1-10): ");
			charisma = sc.nextInt();
		}
		int remain4 = remain3 - charisma;
		if(remain4 > 0){
			System.out.println("You have " + remain4 + " for next time.");
		}
		System.out.println("--------------------------------------------------");
		System.out.println("You are " + name + " the " + title + " of CVHS");
		System.out.println("You're a " + a + " with the following stats!");
		System.out.println("Strength - " + strength);
		System.out.println("Dexterity - " + dexterity);
		System.out.println("Intelligence - " + intelligence);
		System.out.println("Charisma - " + charisma);
		
		
	
	}
}
