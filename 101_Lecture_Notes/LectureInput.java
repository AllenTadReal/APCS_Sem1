import java.util.Scanner; 

class LectureInput{
    public static void main(String args[]) {

    Scanner sc = new Scanner(System.in);
    
    double price1 = 12.99;
    double price2 = 14.99;
    double price3 = 18.99;
    
    System.out.println("🍕 Welcome to the Pizza Palace 🍕");
    System.out.println("Here is our menu:");
    System.out.println("1.🍕🧀 Classic Cheese Pizza - $" + price1);
    System.out.println("2.🍕 Pepperoni Pizza - $" + price2);
    System.out.println("3.🍕🌶️🍅 Make Your Own Pizza - $" + price3);
    System.out.println("");
    System.out.println("What is the name for your order?");
    String name = sc.nextLine();
    
    System.out.println("");
    System.out.println("How many Classic Cheese Pizzas would you like?");
    int quantity1 = sc.nextInt();
    System.out.println("How many Pepperoni Pizzas would you like?");
    int quantity2 = sc.nextInt();
    System.out.println("How many Custom Pizzas would you like?");
    int quantity3 = sc.nextInt();
    System.out.println("");
    
    double total1 = price1 * quantity1;
    double total2 = price2 * quantity2;
    double total3 = price3 * quantity3;
    double total = total1 + total2 + total3;
    
    System.out.println("");
    System.out.println("Your Current Total is: $" + total);
    System.out.println("What Percent would you like to tip?");
    double tipPercent = sc.nextDouble();
    double tip = total * (tipPercent/100);
    double grandtotal = tip + total;
    System.out.println("------------------------");
    
    System.out.println(name + "'s Receipt:");
    System.out.println(quantity1 + " x Classic Cheese Pizzas = " + total1);
    System.out.println(quantity2 + " x Pepperoni Pizzas = " + total2);
    System.out.println(quantity3 + " x Custom Pizzas = " + total3);
    System.out.println("Tip (" + tipPercent + ") = " + tip);
    System.out.println("------------------------");
    System.out.println("Grand Total = " + grandtotal);
    System.out.println("------------------------");
    System.out.println("Thank you for dining out at the Pizza Palace!");



    
    
    
	}
}
