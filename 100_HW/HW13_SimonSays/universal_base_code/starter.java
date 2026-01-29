import java.util.*;
import pkg.*;

class starter {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = sc.nextInt();
        sc.nextLine();
        System.out.println("--------------------------------------");
        /*  Given the Colors class, use the following method calls to help this program.
        Colors.print("Test 1");         // This prints out the value given without a new line   
        Colors.println("Test 2");       // This prints out the value given then a new line
        Colors.print("Test 3", "BRIGHT_Red");       // 2 String parameters: Value, Color of text
        Colors.println("Test 4", "BRIGHT_Red");     // 2 String parameters: Value, Color of text WITH a new line after
        Colors.print("Test 5", "BRIGHT_Red", "BG_Blue");         // 3 String parameters: Value, Color of text, Color of background
        Colors.println("Test 6", "BRIGHT_Red", "BG_Blue");       // 3 String parameters: Value, Color of text, Color of background WITH a new line after
         Notice: for the colors, you must concatenate "BRIGHT_" or "BG_" to the input parameter to get the bright or background versions of the colors.

        // Feel free to comment out the test code above when you start your assignment
        */
        String[] ColorPicker = new String[5];
        ColorPicker[0] = "Purple";
        ColorPicker[1] = "Red";
        ColorPicker[2] = "Green";
        ColorPicker[3] = "Yellow";
        ColorPicker[4] = "Blue";
        boolean BreakTime1 = false;
        boolean BreakTime2 = false;
        if(diff == 1){
            int level = 1;
            boolean BreakTime = false;
            while(true){
                String[] RemColor = new String[level];
                for(int c = 0; c < RemColor.length; c++){
                    int RandomColor = (int)(Math.random() * (5-1) + 1);
                    RemColor[c] = ColorPicker[RandomColor];
                    System.out.println(ColorPicker[RandomColor]);
                }
                System.out.println("");
                System.out.println("--------------------------------------"); 
                System.out.println("Memorize the phrase above!");
                System.out.print("You have : ");
                delay(5);
                System.out.println("\n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n" );
                System.out.println("Please enter the words that you saw on separate lines!");
                String[] SentenceLooker = new String[level];
                for(int i = 0; i < level; i++){
                    SentenceLooker[i] = sc.nextLine();
                }
                for(int i = 0; i < RemColor.length; i++){
                    if(SentenceLooker[i].equals(RemColor[i])){
                        System.out.println("You got it! Onto the next level!");
                        System.out.println("--------------------------------------"); 
                     level++;   
                     }
                     else{
                         System.out.println("You got it wrong! Try again!");
                         System.out.print("WORDS ");
                        for(int x = 0; x < RemColor.length; x++){
                         System.out.print(RemColor[x]);
                         System.out.println(" ");
                        }
                        BreakTime = true;
                          break;
                     }
                     
                }
                if(BreakTime){
                    break;
                }
            }
        }
       else if(diff == 2){
           int level = 1;
           boolean BreakTime = false;
           while(true){
               String[] Text = new String[level];
               String[] TextColor = new String[level];
               for(int i = 0; i < level; i++){
                   int RandomText = (int)(Math.random() * (5-1) + 1);
                   Text[i] = ColorPicker[RandomText];
                   int RandTextColor = (int)(Math.random() * (5-1) + 1);
                   TextColor[i] = ColorPicker[RandTextColor];
                   Colors.println(Text[i], "BRIGHT_" + TextColor[i].toUpperCase());
               }
                System.out.println("");
                System.out.println("--------------------------------------"); 
                System.out.println("Memorize the phrase above!");
                System.out.print("You have : ");
                delay(5);
                System.out.println("\n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n" );
                for(int i = 0; i < level; i++){
                    int TextorColor = (int)(Math.random() * 2);
                    if(TextorColor == 0){
                        System.out.println("Please enter the WORDS that you saw on separate lines!");
                        for(int ii = 0; ii < level; ii++){
                        if(!sc.nextLine().equals(Text[ii])){
                            System.out.println("You got it wrong! Try again!");
                            System.out.print("WORDS ");
                            printArray(Text);
                            BreakTime = true;
                            break;
                        }
                        }
                    }
                        else{
                            System.out.println("Please enter the TEXT COLORS that you saw on separate lines!");
                            for(int ii = 0; ii < level; ii++){
                            if(!sc.nextLine().equals(TextColor[ii])){
                                System.out.println("You got it wrong! Try again!");
                                System.out.print("WORDS ");
                                printArray(TextColor);
                                BreakTime = true;
                                break;
                            }
                            }
                        }
                       
                }
                if(BreakTime){
                            break;
                        }
              else if(!BreakTime){
                  
               System.out.println("You got it! Onto the next level!");
               System.out.println("--------------------------------------"); 
               level++;
              }
           }
      }
        
        else if(diff == 3){
          int level = 1;
          boolean BreakTime = false;
          while(true){
              String[] Text = new String[level];
              String[] TextColor = new String[level];
              String[] BgColor = new String[level];
              for(int i = 0; i < level; i++){
                  Text[i] = ColorPicker[(int)(Math.random() * (5-1) + 1)];
                  TextColor[i] = ColorPicker[(int)(Math.random() * (5-1) + 1)];
                  BgColor[i] = ColorPicker[(int)(Math.random() * (5-1) + 1)];
                  Colors.println(Text[i], "BRIGHT_" + TextColor[i].toUpperCase(), "BG_" + BgColor[i].toUpperCase());
              }
              System.out.println("");
              System.out.println("--------------------------------------"); 
              System.out.println("Memorize the phrase above!");
              System.out.print("You have : ");
              delay(5);
              System.out.println("\n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n \n" );
              for(int i = 0; i < level; i++){
                  int WhichOne = (int)(Math.random() * 3);
                  if(WhichOne == 0){
                      System.out.println("Please enter the WORDS that you saw on separate lines!");
                      if(!sc.nextLine().equals(Text[i])){
                          BreakTime = true;
                          break;
                      }
                  }
                  else if(WhichOne == 1){
                      System.out.println("Please enter the TEXT COLORS that you saw on separate lines!");
                      if(!sc.nextLine().equals(TextColor[i])){
                          BreakTime = true;
                          break;
                      }
                  }
                  else{
                      System.out.println("Please enter the BACKGROUND COLORS that you saw on separate lines!");
                      if(!sc.nextLine().equals(BgColor[i])){
                          BreakTime = true;
                          break;
                      }
                  }
              }
              if(BreakTime){
                  System.out.println("You got it wrong! Try again!");
                  System.out.print("WORDS ");
                  printArray(Text);
                  break;
              }
              System.out.println("You got it! Onto the next level!");
              System.out.println("--------------------------------------"); 
              level++;
              
              
              
          }
        }
        else {
            System.out.println("Wrong number, try again.");
        }
    
    
}
    // This method should take in a String array as a parameter and prints out each element in the array.
    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
	}


    // This method can be called to return a random color. This syntax is the correct syntax for the Colors class. 
    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    // This method can be called to delay for a certain number of seconds.
    // The parameter count represents the number of seconds to delay.
    public static void delay(int count){
        for (int i = 0; i < count; i++) {
			System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
}

