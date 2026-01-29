import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("What symbol would you like to use?");
		String symbol = sc.nextLine();
		System.out.println("What is the width of your box?");
		int width = sc.nextInt();
		System.out.println("What is the height of your box?");
		int height = sc.nextInt();
		
		
	for(int j = 0; j < height; j++){	
		for(int i = 0; i < width; i++){
			System.out.print(symbol + " ");
		}
		System.out.println("");
	}
		
	}
}
