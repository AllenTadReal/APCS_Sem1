
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Would you like to see an animal, object, or face?");
		String random = sc.nextLine();
		
		boolean a = random.equals("animal");
		boolean b = random.equals("Animal");
		boolean c = random.equals("face");
		boolean d = random.equals("Face");
		boolean e = random.equals("object");
		boolean f = random.equals("Object");
		
		if(a || b){
			System.out.println("Here is a cat!");
			System.out.println(" ");
			System.out.println("         ^---^");
			System.out.println("       /  .  . \\");
			System.out.println("       |    *   |");
			System.out.println("       (- -_- - )");
			System.out.println("        \\______/");
		}
		else if(c || d){
			System.out.println("Here is a face!");
			System.out.println(" ");
			System.out.println("        ^^^^^^^^");
			System.out.println("       /  _  _  \\");
			System.out.println("       |  .   . |");
			System.out.println("       |    >   |");
			System.out.println("       | \\___/  | ");
			System.out.println("        \\______/");
		}
		else if(e || f){
			System.out.println("Here is a Mushroom!");
			System.out.println(" ");
			System.out.println("      ______     ");
			System.out.println("     /0    0 \\");
			System.out.println("    /    0    \\   ");
			System.out.println("   /  0     0  \\   ");
			System.out.println("   \\__  0   __/    ");
			System.out.println("     |       |     ");
			System.out.println("     |       |     ");
			System.out.println("     |       |     ");
			System.out.println("     |       |     ");
			System.out.println("     \\______ /  ");
			
	}
	else{
		System.out.println("You didn't chose one of the three choices. Please rerun the program.");
	}
	
	
	}
}
