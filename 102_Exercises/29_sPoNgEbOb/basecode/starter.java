import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter a word or phrase:");
		String str = sc.nextLine();
		System.out.println(" ");
		System.out.println("Your word/phrase as sPoNgE cAsE:");
		while(str.indexOf(" ") != -1){
			String word = str.substring(0, str.indexOf(" "));
			System.out.print(spongeword(word) + " ");
			str = str.substring(str.indexOf(" ") + 1);
		}
		System.out.println(spongeword(str));
	}	
			public static String spongeword(String str){
				String ans = "";
				for(int i = 0; i < str.length(); i++){
				String segment = str.substring(i, i + 1);
				if(i % 2 == 0){
					segment = segment.toLowerCase();
				}
				else if(i % 2 != 0){
					segment = segment.toUpperCase();
				}
				else{
					System.out.println("word");
				}
				ans = ans + segment;
				
			}
			return ans;
	}
}
