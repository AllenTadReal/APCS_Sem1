package pkg;
import java.util.Scanner;
import java.util.Random;


public class BaseClass {
	String color;
	String size;
	String brand;
	int NumOf;
	double SingleCost;
	double TotalCost;
	
	
	public BaseClass() {
		color = "Unkown";
		size = "Unkown";
		brand = "Unkown";
		NumOf = 0;
		SingleCost = 0.0;
		TotalCost = 0.0;
	}
	
	
	public BaseClass(String color, String size, String brand, int NumOf, double SingleCost){
		this.color = color;
		this.size = size;
		this.brand = brand;
		this.NumOf = NumOf;
		this.SingleCost = TotalCost;
		TotalCost = TotalCostCalculator();
	}
	
	
	public void setColor(String color){
		this.color = color;
	}
	public void setSize(String size){
		this.size = size;
	}
	public void setBrand(String brand){
		this.brand = brand;
	}
	public void setNumOf(int NumOf){
		this.NumOf = NumOf;
	}
	public void setSingleCost(double SingleCost){
		this.SingleCost = SingleCost;
	}
	public void setTotalCost(double TotalCost){
		this.TotalCost = TotalCost;
	}
	
	
	public String getColor(){
		return color;
	}
	public String getSize(){
		return size;
	}
	public String getBrand(){
		return brand;
	}
	public int getNumOf(){
		return NumOf;
	}
	public double getSingleCost(){
		return SingleCost;
	}
	public double TotalCostCalculator(){
		TotalCost =	SingleCost * (double)NumOf;
		return TotalCost;
	}

}
