import pkg.*;
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		BaseClass one = new BaseClass();
		BaseClass two = new BaseClass("Red", "M", "Gucci", 3, 100.50);
		System.out.println(one.getColor());
		System.out.println(one.getBrand());
		System.out.println(one.getNumOf());
		System.out.println(two.getColor());
		System.out.println(two.getBrand());
		System.out.println(two.getNumOf());
		two.setNumOf(54);
		System.out.println(two.getNumOf());
		System.out.println(two.TotalCostCalculator());
	}
}
