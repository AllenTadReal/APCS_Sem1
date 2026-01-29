import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("The goal of the game is to guess a word with two hints!");
			int x = (int)(Math.random() * (4-1) + 1);
			boolean one = x == 1;
			boolean two = x == 2;
			boolean three = x == 3;
			
		if(one){
			System.out.println("It's a scaly animal!");
			System.out.print("What is your guess? ");
			String snake = sc.nextLine();
			System.out.println("");
			boolean real = snake.equals("snake");
			boolean real1 = snake.equals("Snake");
			
			if(real || real1){
				System.out.println("You got it! Woo!");
			}
			else
			{
				System.out.println("You sadly didn't guess right, here's another hint!");
				System.out.println("It has no legs!");
				String snake2 = sc.nextLine();
				boolean real2 = snake2.equals("Snake");
				boolean real22 = snake2.equals("snake");
				
				if(real2 || real22){
					System.out.println("You got it! Woo!");
				}
				else
				{
					System.out.println("The answer was snake, better luck next time!");
				}

			}
		}
		
		
		
		
		
		if(two){
			System.out.println("It's a vegetable!");
			System.out.print("What is your guess? ");
			String carrot = sc.nextLine();
			System.out.println("");
			boolean real3 = carrot.equals("carrot");
			boolean real33 = carrot.equals("Carrot");
			
			if(real3 || real33){
				System.out.println("You got it! Woo!");
			}
			else
			{
				System.out.println("You sadly didn't guess right, here's another hint!");
				System.out.println("It's most commonly orange!");
				String carrot2 = sc.nextLine();
				boolean real4 = carrot2.equals("Carrot");
				boolean real44 = carrot2.equals("carrot");
				
				if(real4 || real44){
					System.out.println("You got it! Woo!");
				}
				else
				{
					System.out.println("The answer was carrot, better luck next time!");
				}

			}
		}
		
		
		
		
		if(three){
			System.out.println("It's a planet!");
			System.out.print("What is your guess? ");
			String saturn = sc.nextLine();
			System.out.println("");
			boolean real5 = saturn.equals("saturn");
			boolean real55 = saturn.equals("Saturn");
			
			if(real5 || real55){
				System.out.println("You got it! Woo!");
			}
			else
			{
				System.out.println("You sadly didn't guess right, here's another hint!");
				System.out.println("It's famous for its rings!");
				String saturn2 = sc.nextLine();
				boolean real6 = saturn2.equals("Saturn");
				boolean real66 = saturn2.equals("saturn");
				
				if(real6 || real66){
					System.out.println("You got it! Woo!");
				}
				else
				{
					System.out.println("The answer was saturn, better luck next time!");
				}

			}
		}
	}
}
