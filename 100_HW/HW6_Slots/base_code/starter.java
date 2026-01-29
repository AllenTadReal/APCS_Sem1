

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("1. Each player starts with $100.");
		System.out.println("2. Input a wager less than your total amount of money.");
		System.out.println("3. The slot machine will roll 3 numbers from 1 to 10.");
		System.out.println(" a. If two numbers match, you double your money.");
		System.out.println(" b. If three numbers match, you triple your money.");
		System.out.println(" c. If none match, you lose your money.");
		
		System.out.println(" ");
		System.out.println("-----------------------------------------");
		System.out.println(" ");
		System.out.print("Would you like to do some testing? (Yes/yes/Y/y): ");
		String decision = sc.nextLine();
		System.out.println(" ");
		
		boolean a = decision.equals("Yes");
		boolean b = decision.equals("yes");
		boolean c = decision.equals("Y");
		boolean d = decision.equals("y");
		
		boolean e = decision.equals("No");
		boolean f = decision.equals("no");
		boolean g = decision.equals("N");
		boolean h = decision.equals("n");
		
		
		
		int moolah = 100;
		
		if(e || f || g || h){
			System.out.println("Sorry to see you go! You still have $" + moolah + " left for next time!");
		}
		
		while(a || b || c || d){
			System.out.print("You have $" + moolah + " How much would you like to wager?: ");
			int decision2 = sc.nextInt();
			System.out.println(" ");
			
				if(decision2 <= 0 || decision2 > 100){
					System.out.println("You can't wager negative numbers, 0, or anything greater than 100!");
					decision2 = sc.nextInt();
				}
				
				int x = (int)(Math.random() * (11 - 1) + 1);
				int y = (int)(Math.random() * (11 - 1) + 1);
				int z = (int)(Math.random() * (11 - 1) + 1);
				
				System.out.println("_______________________");
				System.out.println("|  " + x + "  |  " + y + "  |  " + z + "  |  ");
				System.out.println("_______________________");
				
					if( x == y && y == z){
						moolah = moolah + decision2 * 2;
						System.out.println("You won! You're wager has now been tripled!");
						System.out.println("You now have " + moolah + " .");
					}
					else if((x == y && x != z) || (x == z && x != y) || (y == z && y != x)){
						moolah = moolah + decision2;
						System.out.println("You won! You're wager has now been doubled!");
						System.out.println("You now have " + moolah + " .");
					}
					else
					{
						moolah = moolah - decision2;
						System.out.println("You didn't win this time, better luck next time!");
						System.out.println("You now have " + moolah + " remaining.");
					}
					if(moolah == 0){
						System.out.println("You have lost all your money, there's nothing left to wager!");
						break;
					}
					System.out.print("Do you want to continue wagering? (Yes/yes/Y/y): ");
					sc.nextLine();
					decision = sc.nextLine();
					
					a = decision.equals("Yes");
					b = decision.equals("yes");
					c = decision.equals("Y");
					d = decision.equals("y");

					e = decision.equals("No");
					f = decision.equals("no");
					g = decision.equals("N");
					h = decision.equals("n");
					
					if(e || f || g || h){
						break;
					}

					
					System.out.println(" ");
					System.out.println("-----------------------------------------");
				
		}
		System.out.println(" ");
		System.out.println("You ended off with $" + moolah + " in your pockets!");
		
	}
}
