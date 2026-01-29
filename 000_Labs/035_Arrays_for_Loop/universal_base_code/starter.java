import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		
		int[] randomNINJA = new int[1000];
		
		for(int i = 0; i < 1000; i++){
			randomNINJA[i] = (int)(Math.random() * (101 - 1) + 1);
		}
		
		for(int c = 0; c < 1000; c++){
			System.out.println(randomNINJA[c]);
		}


		
	}
}
