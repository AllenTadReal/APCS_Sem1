import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void toStringArray(int[] arr){
		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i] + " ");
		}
	}
	public static int getArrayAverage(int[] arr){
		int x = 0;
		for(int i = 0; i < arr.length; i++){
			x += arr[i];
		}
		x = x / arr.length;
		return x;
	}
	public static int getArrayMax(int[] arr){
		int MAX = 0;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] > MAX){
				MAX = arr[i];
			}
		}
		return MAX;
	}
	public static int getArrayMin(int[] arr){
		int MIN = Integer.MAX_VALUE;
		for(int i = 0; i < arr.length; i++){
			if(arr[i] < MIN){
				MIN = arr[i];
			}
		}
		return MIN;
	}
	public static void main(String args[]) {
		int[] arryay = new int[100];
		for(int i = 0; i < arryay.length; i++){
			arryay[i] = (int)(Math.random() * (101 - 1) + 1);
		}
		System.out.println("The elements are:");
		System.out.println("---------------------------------");
		toStringArray(arryay);
		System.out.println("---------------------------------");
		System.out.println("The maximum of 100 random numbers is: " + getArrayMax(arryay));
		System.out.println("The minimum of 100 random numbers is: " + getArrayMin(arryay));
		System.out.println("The average of 100 random numbers is: " + getArrayAverage(arryay));

		
	}
}
