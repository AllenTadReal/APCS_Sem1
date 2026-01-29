import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("How many rows would you like for your 2D array?");
		int rows = sc.nextInt();
		System.out.println("How many columns would you like for your 2D array?");
		int columns = sc.nextInt();
		int[][] arr = new int[rows][columns];
		for(int r = 0; r < arr.length; r++){
			for(int c = 0; c < arr[0].length; c++){
				arr[r][c] = (int)(Math.random() * (11-1) + 1);
			}
		}
		printArray(arr);
		System.out.println("The row average is " + findRowAverage(arr));
		System.out.println("The average of the 2D array is " + findArrayAverage(arr));

		
	}
	
	public static double findRowAverage(int[][] arr){
		Scanner sc = new Scanner(System.in);
		System.out.println("What row would you like to get the average of?");
		int res = sc.nextInt();
		double avg = 0.0;
		for(int c = 0; c < arr[0].length; c++){
			avg += arr[res][c];
		}
		avg = avg / arr[res].length;
		avg = avg * 100;
		avg = (int)(avg);
		avg = avg / 100;
		return avg;
	}
	public static void printArray(int[][] arr){
		System.out.println("---------------------------------------");
		for(int r = 0; r < arr.length; r++){
			for(int c = 0; c < arr[0].length; c++){
				System.out.print(arr[r][c] + " ");
			}
			System.out.println(" ");
		}
		System.out.println("---------------------------------------");
	}
	public static double findArrayAverage(int[][] arr){
		double avg = 0.0;
		for(int r = 0; r < arr.length; r++){
			for(int c = 0; c < arr[0].length; c++){
				avg += arr[r][c];
			}
		}
		avg = avg / (arr.length * arr[0].length);
		return avg;
	}
}
