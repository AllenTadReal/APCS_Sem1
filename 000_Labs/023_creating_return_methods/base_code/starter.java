
import java.util.Scanner;

class starter {
	
	public static int pow(int a3, int b){
		int answer = 1;
		int counter = 0;
		
		while(counter < b){
			answer = answer * a;
			counter = counter + 1;
		}
		return answer;
	}
	
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("What is your base number?");
		int first = sc.nextInt();
		System.out.println("What is your exponent number?");
		int second = sc.nextInt();
		int power = pow(first, second);
		System.out.print("Your answer is: ");
		System.out.print(power);
		



		
	}
}
