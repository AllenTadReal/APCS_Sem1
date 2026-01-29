package pkg;
import java.util.*;

public class ShoppingCartItem {
private String itemName;
private double itemCost;
private int quantity;

public ShoppingCartItem(){
    itemName = "Nothing";
    itemCost = 0.0;
    quantity = 0;
}
public ShoppingCartItem(String itemName, double itemCost, int quantity){
    this.itemName = itemName;
    this.itemCost = itemCost;
    this.quantity = quantity;
}

public void cartToString(){
    System.out.println("You have " + quantity + " of " + itemName + " for $" + itemCost + " each.");
}

public String getItemName(){
    return itemName;
}
public int getQuantity(){
    return quantity;
}
public double getitemCost(){
    return itemCost;
}
public double getTotalCost(){
    double totalcost = quantity * itemCost;
    return totalcost;
}
public double getTotalWithTax(){
    double totalcost = quantity * itemCost;
    double costwithtax = totalcost * 0.12;
    double totalcostwithtax = costwithtax + totalcost;
    return totalcostwithtax;
}
public double quantityToCostCalculator(int a){
    quantity = a;
    double bigcost = quantity * itemCost;
    return bigcost;
}
public boolean compareItemCost(ShoppingCartItem a){
    if(this.itemCost < a.getitemCost()){
        return true;
    }
    else{
        return false;
    }
}

}
