import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		
		int[] arr1 = new int[1001];
		int i = 0;
		int b = 0;
		while(i < 1001){
			arr1[i] = b + 3;
			i++;
			b = b + 3;
		}
		
		
		int[] arr2 = new int[1001];
		int ii = 0;
		int c = 1001;
		
		while(ii < 1001){
			arr2[ii] = c - 1;
			ii++;
			c--;
		}
		
		int z = 0;
		while(z < 1001){
			System.out.print(arr1[z] + ", ");
			z++;
		} 
		
		System.out.println(" ");
		System.out.println(" ");
		System.out.println("--------------------------------------------");
		System.out.println(" ");
		
		int s = 0;
		while(s < 1001){
			System.out.print(arr2[s] + ", ");
			s++;
		}
	}
}
