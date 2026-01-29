import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int[] arr = new int[(int)(Math.random() * (201 - 51) + 51)];
		for(int i = 0; i < arr.length; i++){
			arr[i] = (int)(Math.random() * (101 - 1) + 1);
		}
		
		System.out.println("The elements are:");
		System.out.println("---------------------------------");
		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i] + " ");
		}
		System.out.println(" ");
		System.out.println("---------------------------------");
		
		System.out.println("There are " + arr.length + " number of elements.");
		
		int MAX = 0;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] > MAX){
				MAX = arr[i];
			}
		}
		System.out.println("The maximum of " + arr.length + " random numbers is: " + MAX);
		
		int MIN = Integer.MAX_VALUE;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] < MIN){
				MIN = arr[i];
			}
		}
		System.out.println("The minumum of " + arr.length + " random numbers is: " + MIN);

		double x = 0;
		for(int i = 0; i < arr.length; i++){
			x += arr[i];
		}
		x = x / arr.length;
		x = x * 100;
		x = (int)(x);
		x = x / 100;
		System.out.println("The average of " + arr.length + "random numbers is: " + x);
		
	}
}
