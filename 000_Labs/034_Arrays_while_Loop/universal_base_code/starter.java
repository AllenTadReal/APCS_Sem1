import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		
		int[] randombenny = new int[1000];
		int i = 0;
		while(i < 1000){
			randombenny[i] = (int)(Math.random() * (1001 - 1) + 1);
			System.out.println(randombenny[i]);
			i++;
		}


		
	}
}
