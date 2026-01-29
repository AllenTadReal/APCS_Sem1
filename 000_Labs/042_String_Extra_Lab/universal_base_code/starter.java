import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a sentence.");
		String input = sc.nextLine();
		String before = input;
		String after = "";
		
		while(input.indexOf(" ") != -1){
			String word = input.substring(0, input.indexOf(" "));
			after = word + " " + after;
			input = input.substring(input.indexOf(" ") + 1);
		}
		after = input + " " + after;
		System.out.println(after);

		
	}
}
