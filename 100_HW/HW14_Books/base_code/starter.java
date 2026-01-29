import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws FileNotFoundException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the file name of one of the text files in the \'books\' folder: (Ex: test.txt)");
		String textFile = sc.nextLine();		// This is one of the files in the 'books' folder. It MUST exist.
		String[] arr = fillArray(textFile);		// Uses the fillArray method that has been built below. This fills the array 'arr' with each word individually in the text file.
		System.out.println();

		while(true){
			System.out.println("What action would you like to take?");
			System.out.println("1. Check text file (file)");
			System.out.println("2. Print the text given (print)");
			System.out.println("3. Print the text backwards (printBack)");
			System.out.println("4. Print a certain number of words (printNum)");
			System.out.println("5. Change the text file (change)");
			System.out.println("6. Check the number of words in a text (check)");
			System.out.println("7. Most common word (common)");
			String choice = sc.nextLine();
			System.out.println();

			if(choice.equals("file")){
				System.out.println(textFile);
			}
			else if(choice.equals("print")){
				printsArray(arr);
			}
			else if(choice.equals("printBack")){
				printsArrayBack(arr);
			}
			else if(choice.equals("printNum")){
				System.out.println("How many words of the text would you like to print?");
				int choice2 = sc.nextInt(); 
				sc.nextLine();
				printsNumber(arr, choice2);
			}
			else if(choice.equals("change")){
				System.out.println("What is the file name of the text? (Ex: joe.txt)");
				String newChoice = sc.nextLine();
				textFile = newChoice;
				arr = fillArray(textFile);
			}
			else if(choice.equals("check")){
				System.out.println("What word/phrase would you like to check?");
				String choice3 = sc.nextLine();
				
				System.out.println("There are " + checksArray(arr, choice3) + " many '" + choice3 + "' in " + textFile);
			}
			else if(choice.equals("common")){
				System.out.println("The most common word in the text is: " + mostCommon(arr));
			}
			else{
				System.out.println("Invalid Input.");
			}

			System.out.println("---------------------------------------------------------------");
		}
	}

	public static void printsArray(String[] arr){
		System.out.println("------------------------------------Printing Forward------------------------------------");
			for(int i = 0; i < arr.length; i++){
				System.out.print(arr[i] + " ");
			}
			System.out.println("");
			System.out.println("------------------------------------Printing Forward------------------------------------");
	}

	public static void printsArrayBack(String[] arr){
		System.out.println("------------------------------------Printing Backward------------------------------------");
		for(int i = arr.length - 1; i > 0; i--){
			System.out.print(arr[i] + " ");
		}
		System.out.println("");
		System.out.println("------------------------------------Printing Backward------------------------------------");
	}

	public static void printsNumber(String[] arr, int num){
			System.out.println("------------------------------------Printing " + num + " Number of Words------------------------------------");
			for(int i = 0; i < arr.length; i++){
				System.out.print(arr[i] + " ");
				if(i == num - 1){
					break;
				}
			}
			System.out.println("");
			System.out.println("------------------------------------Printing " + num + " Number of Words------------------------------------");
	}

	public static int checksArray(String[] arr, String check){
		int c = 0;
		for(int i = 0; i < arr.length; i++){
			if(arr[i].equals(check)){
				c++;
			}
		}
		return c;
	}


	/* ---------------------------------------------------------------------------------------
		The mostCommon method finds the most common word in the given array.
		It returns the String of the most common word.
		This is a harder method but is doable!
		Do this one last!
	*/
	public static String mostCommon(String[] arr){
		String commonest = " ";
		int c = 0;
		for(int i = 0; i < arr.length - 1; i++){
			int countnation = 0;
			for(int j = 0; j < arr.length; j++){
				if(arr[i].equals(arr[j])){
					countnation++;
				}
			}
			if(countnation > c){
				c = countnation;
				commonest = arr[i];
			}
		}
		return commonest;
	}

	public static String[] fillArray(String arg) throws FileNotFoundException {
		File text = new File("./books/" + arg);
		Scanner sc = new Scanner(text);
		int lineNumber = 0;
		while(sc.hasNext()){
			sc.next();
			lineNumber++;
		}

		String[] arr = new String[lineNumber];
		sc = new Scanner(text);
		for(int i = 0; i < lineNumber; i++){
			arr[i] = sc.next();
        }
		return arr;
	}

}
