import java.util.Scanner;

class starter {
	
	public static boolean checkPrime(int a){
		int b = 2;
		while(b < a){
			if(a % b == 0){
				return false;
			}
			b++;
		}
		return true;
	}
	public static void printPrimes(int a){
		int b = 2;
		while(b < a){
			if(checkPrime(b)){
				System.out.println(b);
			}
			b++;
			
		}
	}
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Input a number and we'll print out every prime until that number: ");
	int lesSee = sc.nextInt();
	
	printPrimes(lesSee);
	
	
	}
}
