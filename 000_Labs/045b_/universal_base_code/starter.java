/*
 *	Author:  
 *  Date: 
*/

import java.util.*;

class starter {
	public static void main(String args[]) {
		/*
			Create a program that creates a crossword puzzle hiding 1 word given by the user!

			3. Choose what direction the word should hide in
				- Vertical, Horizontal, Diagonal
			4. For each letter in the word, hide it into a spot in the 2D array
				- This spot should be chosen randomly within the bounds of the 2D array
			5. Once the word is stored in the array, fill up the rest of the array
				- Note what value is stored in the String array and replacing non-filled values with random letters
				- Given the letters array, choose a random letter to populate it with
			6. Print out the crossword puzzle!
		*/
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a word that you'd like to hide in a crossword:");
		String hidden = sc.nextLine();
		String[][] words = new String[hidden.length() + 5][hidden.length() + 5];
		int rand = (int)(Math.random() * (4 - 1) + 1);
		int hid = hidden.length();
		
		String[] letters = {
            "a","b","c","d","e","f","g","h","i","j",
            "k","l","m","n","o","p","q","r","s","t",
            "u","v","w","x","y","z"
        };
        for(int r = 0; r < words.length; r++){
        	for(int c = 0; c < words[0].length; c++){
        		words[r][c] = letters[(int)(Math.random() * 26)];
        	}
        }
        
        if(rand == 1){  //v
        int c = (int)(Math.random() * (words[0].length));
        int counter = 0;
        	for(int r = (int)(Math.random() * 6); r < hidden.length(); r++){
        			words[r][c] = hidden.substring(counter, counter + 1);
        			counter++;
        	}
        }
        else if(rand == 2){ //h
        int r = (int)(Math.random() * words.length);
        int counter = 0;
        	for(int c = (int)(Math.random() * 6); c < hidden.length(); c++){
        			words[r][c] = hidden.substring(counter, counter + 1);
        			counter++;
        	}
        }
        else if(rand == 3){ //d
        	int r = (int)(Math.random() * 6);
        	int c = (int)(Math.random() * 6);
        	int counter = 0;
        	    for(int i = 0; i < hidden.length(); i++){
        	        words[r][c] = hidden.substring(counter, counter + 1);
        	        counter++;
        	        r++;
        	        c++;
        	    }
        }
        System.out.println("-----Crossword Puzzle-----");
        for(String[] rows : words){
            for(String vals : rows){
                System.out.print(vals + " ");
            }
            System.out.println("");
        }
		
	}
}
