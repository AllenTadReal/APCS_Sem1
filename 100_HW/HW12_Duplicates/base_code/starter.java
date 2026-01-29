import java.util.*;

class starter {
	public static void main(String args[]) {

	int[] arr = new int[20];
	
	for(int i = 0; i < 20; i++){
		arr[i] = (int)(Math.random() * (11 - 1) + 1);
	}
	
	System.out.println("----------------------------------------------------");
	System.out.println("These are the 20 numbers");
	
	for(int i = 0; i < 20; i++){
		System.out.print(arr[i] + " ");
	}
	
	System.out.println("");
	System.out.println("----------------------------------------------------");
	int x = (int)(Math.random() * (11 - 1) + 1);
	System.out.println("The random number to look for is " + x);
	int DupCounter = 0;
	
	for(int i = 0; i < 20; i++){
		if(arr[i] == x){
			System.out.println("Duplicate found at index " + i);
			DupCounter++;
		}
	}
	
	System.out.println("Total number of duplicates for " + x + " is " + DupCounter);
	System.out.println("----------------------------------------------------");
	System.out.println("Looking for two in a row:");
	
	for(int i = 0; i < 19; i++){
		if(arr[i] == arr[i + 1]){
			System.out.println("Two in a row found at indexes " + i + " and " + (i + 1) + " . The number is " + arr[i]);
		}
	}






	}
}
