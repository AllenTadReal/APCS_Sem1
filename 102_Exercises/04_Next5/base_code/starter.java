
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Please enter a number: ");
		int numba = sc.nextInt();
		System.out.println("");
		System.out.println("Here are the next 5 numbers!");
		int numba1 = numba + 1;
		int numba2 = numba + 2;
		int numba3 = numba + 3;
		int numba4 = numba + 4;
		int numba5 = numba + 5;
		System.out.println(numba1 + ", " + numba2 + ", " + numba3 + ", " + numba4 + ", " + numba5);
		System.out.println("Here are the next 5 multiples of " + numba +"!");
		int numba11 = numba * 1;
		int numba22 = numba * 2;
		int numba33 = numba * 3;
		int numba44 = numba * 4;
		int numba55 = numba * 5;
		int numba66 = numba * 6;
        System.out.println(numba11 + ", " + numba22 + ", " + numba33 + ", " + numba44 + ", " + numba55 + ", " + numba66);
        System.out.println("Here is " + numba + " divided by 100!");
        double numba67 = numba/100.0;
        System.out.println(numba67);
        System.out.println("Here is " + numba + " divided by 10!");
        double numba77 = numba/10.0;
        System.out.println(numba77);

	}
}
