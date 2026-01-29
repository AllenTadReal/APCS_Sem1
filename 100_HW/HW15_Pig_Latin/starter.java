import java.util.Scanner;
class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a sentence.");
		String input = sc.nextLine();
		String word = "";
		if(input.indexOf(" ") == -1){
			word = input;
			if(!(word.substring(0, 1).equals("a") || word.substring(0, 1).equals("e") || word.substring(0, 1).equals("i") || word.substring(0, 1).equals("o") || word.substring(0, 1).equals("u") || word.substring(0, 1).equals("y") || word.substring(0, 1).equals("A") || word.substring(0, 1).equals("E") || word.substring(0, 1).equals("I") || word.substring(0, 1).equals("O") || word.substring(0, 1).equals("U") || word.substring(0, 1).equals("Y"))){
				if(!(word.substring(1, 2).equals("a") || word.substring(1, 2).equals("e") || word.substring(1, 2).equals("i") || word.substring(1, 2).equals("o") || word.substring(1, 2).equals("u") || word.substring(1, 2).equals("y") || word.substring(1, 2).equals("A") || word.substring(1, 2).equals("E") || word.substring(1, 2).equals("I") || word.substring(1, 2).equals("O") || word.substring(1, 2).equals("U") || word.substring(1, 2).equals("Y"))){
					System.out.print(word.substring(2) + "-" + word.substring(0,2) + "ay");
				}
				else if(word.substring(1, 2).equals("a") || word.substring(1, 2).equals("e") || word.substring(1, 2).equals("i") || word.substring(1, 2).equals("o") || word.substring(1, 2).equals("u") || word.substring(1, 2).equals("y") || word.substring(1, 2).equals("A") || word.substring(1, 2).equals("E") || word.substring(1, 2).equals("I") || word.substring(1, 2).equals("O") || word.substring(1, 2).equals("U") || word.substring(1, 2).equals("Y")){
						System.out.print(word.substring(1) + "-" + word.substring(0,1) + "ay ");
				}
			}
			else{
				System.out.println(word + "-way" );
			}
		}
		while(input.indexOf(" ") != -1){
			 word = input.substring(0, input.indexOf(" "));
			if(!(word.substring(0, 1).equals("a") || word.substring(0, 1).equals("e") || word.substring(0, 1).equals("i") || word.substring(0, 1).equals("o") || word.substring(0, 1).equals("u") || word.substring(0, 1).equals("y") || word.substring(0, 1).equals("A") || word.substring(0, 1).equals("E") || word.substring(0, 1).equals("I") || word.substring(0, 1).equals("O") || word.substring(0, 1).equals("U") || word.substring(0, 1).equals("Y"))){
				if(!(word.substring(1, 2).equals("a") || word.substring(1, 2).equals("e") || word.substring(1, 2).equals("i") || word.substring(1, 2).equals("o") || word.substring(1, 2).equals("u") || word.substring(1, 2).equals("y") || word.substring(1, 2).equals("A") || word.substring(1, 2).equals("E") || word.substring(1, 2).equals("I") || word.substring(1, 2).equals("O") || word.substring(1, 2).equals("U") || word.substring(1, 2).equals("Y"))){
					System.out.print(word.substring(2) + "-" + word.substring(0,2) + "ay ");
				}
				else if(word.substring(1, 2).equals("a") || word.substring(1, 2).equals("e") || word.substring(1, 2).equals("i") || word.substring(1, 2).equals("o") || word.substring(1, 2).equals("u") || word.substring(1, 2).equals("y") || word.substring(1, 2).equals("A") || word.substring(1, 2).equals("E") || word.substring(1, 2).equals("I") || word.substring(1, 2).equals("O") || word.substring(1, 2).equals("U") || word.substring(1, 2).equals("Y")){
						System.out.print(word.substring(1) + "-" + word.substring(0,1) + "ay ");
				}
			}
			else{
				System.out.println(word + "-way" );
			}
			input = input.substring(input.indexOf(" ") + 1);
		}
		word = input;
		if(!(word.substring(0, 1).equals("a") || word.substring(0, 1).equals("e") || word.substring(0, 1).equals("i") || word.substring(0, 1).equals("o") || word.substring(0, 1).equals("u") || word.substring(0, 1).equals("y") || word.substring(0, 1).equals("A") || word.substring(0, 1).equals("E") || word.substring(0, 1).equals("I") || word.substring(0, 1).equals("O") || word.substring(0, 1).equals("U") || word.substring(0, 1).equals("Y"))){
				if(!(word.substring(1, 2).equals("a") || word.substring(1, 2).equals("e") || word.substring(1, 2).equals("i") || word.substring(1, 2).equals("o") || word.substring(1, 2).equals("u") || word.substring(1, 2).equals("y") || word.substring(1, 2).equals("A") || word.substring(1, 2).equals("E") || word.substring(1, 2).equals("I") || word.substring(1, 2).equals("O") || word.substring(1, 2).equals("U") || word.substring(1, 2).equals("Y"))){
					System.out.print(word.substring(2) + "-" + word.substring(0,2) + "ay");
				}
				else if(word.substring(1, 2).equals("a") || word.substring(1, 2).equals("e") || word.substring(1, 2).equals("i") || word.substring(1, 2).equals("o") || word.substring(1, 2).equals("u") || word.substring(1, 2).equals("y") || word.substring(1, 2).equals("A") || word.substring(1, 2).equals("E") || word.substring(1, 2).equals("I") || word.substring(1, 2).equals("O") || word.substring(1, 2).equals("U") || word.substring(1, 2).equals("Y")){
						System.out.print(word.substring(1) + "-" + word.substring(0,1) + "ay ");
				}
			}
			else{
				System.out.println(word + "-way" );
			}
}
}
