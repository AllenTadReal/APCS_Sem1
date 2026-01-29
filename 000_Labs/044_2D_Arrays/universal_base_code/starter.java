import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int[][] dontpls = new int[2][6];
		dontpls[0][0] = 113456789;
		dontpls[0][1] = 234213432;
		dontpls[0][2] = 321345678;
		dontpls[0][3] = 423233;
		dontpls[0][4] = 523234;
		dontpls[0][5] = 62314;
		dontpls[1][0] = 16789;
		dontpls[1][1] = 212323;
		dontpls[1][2] = 3987;
		dontpls[1][3] = 456789;
		dontpls[1][4] = 232423;
		dontpls[1][5] = 63;
		
		System.out.println("The integer 2D array has " + dontpls.length + " rows and " + dontpls[0].length + " columns.");
		System.out.println("The 2D array is the following:");
		System.out.println(dontpls[0][0] + " " + dontpls[0][1] + " " + dontpls[0][2] + " " + dontpls[0][3] + " " + dontpls[0][4] + " " + dontpls[0][5]);
		System.out.println(dontpls[1][0] + " " + dontpls[1][1] + " " + dontpls[1][2] + " " + dontpls[1][3] + " " + dontpls[1][4] + " " + dontpls[1][5]);
	}
}
