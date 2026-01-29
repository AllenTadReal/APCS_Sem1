import java.util.Scanner;

class starter {
    
    public static String getObject(){
        int num1 = (int)(Math.random() * (4-1) + 1);
        
        if(num1 == 1){
            return "rock";
        }
        else if(num1 == 2){
            return "paper";
        }
        else{
            return "scissors";
        }
    }
    public static int compare2(String a, String b){
        if(a.equals(b)){
            return 0;
        }
        else if((a.equals("rock") && b.equals("scissors")) || (a.equals("paper") && b.equals("rock")) || (a.equals("scissors") && b.equals("paper"))){
            return 1;
        }
        else{
            return 2;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        while(true){
        System.out.println("Would you like to play the computer? (yes/no/done)");
        String decision = sc.nextLine();
        
        System.out.println(" ");
        System.out.println("--------------------------------------------------------------");
        
        if(decision.equals("Yes") || decision.equals("yes")){
            System.out.println("Please enter rock/paper/scissors: ");
            String ObDec = sc.nextLine();
            String CompOb = getObject();
            
            if((ObDec.equals("Scissors") || ObDec.equals("scissors") && (CompOb.equals("rock")))){
                System.out.println("You lost! :(");
                System.out.println(" ");
                System.out.println("--------------------------------------------------------------");
            }
            else if((ObDec.equals("Scissors") || ObDec.equals("scissors") && (CompOb.equals("paper")))){
                System.out.println("You won !!!!!");
                System.out.println(" ");
                System.out.println("--------------------------------------------------------------");
            }
            else if((ObDec.equals("Scissors") || ObDec.equals("scissors") && (CompOb.equals("scissors")))){
                System.out.println("You tied!");
                System.out.println(" ");
                System.out.println("--------------------------------------------------------------");
            }
            else if((ObDec.equals("Rock") || ObDec.equals("rock") && (CompOb.equals("rock")))){
                System.out.println("You tied!");
                System.out.println(" ");
                System.out.println("--------------------------------------------------------------");
            }
            else if((ObDec.equals("Rock") || ObDec.equals("rock") && (CompOb.equals("paper")))){
                System.out.println("You lost! :(");
                System.out.println(" ");
                System.out.println("--------------------------------------------------------------");
            }
            else if((ObDec.equals("Rock") || ObDec.equals("rock") && (CompOb.equals("scissors")))){
                System.out.println("You won !!!!!");
                System.out.println(" ");
                System.out.println("--------------------------------------------------------------");
            }
            else if((ObDec.equals("Paper") || ObDec.equals("paper") && (CompOb.equals("rock")))){
                System.out.println("You won !!!!!");
                System.out.println(" ");
                System.out.println("--------------------------------------------------------------");
            }
            else if((ObDec.equals("Paper") || ObDec.equals("paper") && (CompOb.equals("paper")))){
                 System.out.println("You tied!");
                 System.out.println(" ");
                System.out.println("--------------------------------------------------------------");
            }
            else if((ObDec.equals("Paper") || ObDec.equals("paper") && (CompOb.equals("scissors")))){
                System.out.println("You lost! :(");
                System.out.println(" ");
                System.out.println("--------------------------------------------------------------");
            }
        }
        else if(decision.equals("no") || decision.equals("No")){
            System.out.println("How many times would you like the computer to play itself?");
            int NumofTimes = sc.nextInt();
            sc.nextLine();
            
            int p1wins = 0;
            int p2wins = 0;
            int ties = 0;
            int counter = 1;
            
            while(counter <= NumofTimes){
                String Player1 = getObject();
                String Player2 = getObject();
                
                int result = compare2(Player1, Player2);
                
                if(result == 0){
                    ties++;
                }
                else if(result == 1){
                    p1wins++;
                }
                else if(result == 2){
                    p2wins++;
                }
                counter++;
            }
            System.out.println("Player 1 wins:" + p1wins);
            System.out.println("Player 2 wins:" + p2wins);
            System.out.println("Ties:" + ties);
            System.out.println(" ");
            System.out.println("--------------------------------------------------------------");
        }
       
        else if(decision.equals("done") || decision.equals("Done")){
            System.out.println("Thanks for playing!");
            break;
        }
        
        }
    }
}
