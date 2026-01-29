import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Warrior[] Gimli = new Warrior[100];
		for(int i = 0; i < Gimli.length; i++){
			Gimli[i] = new Warrior();
		}
		Wizard[] Gandalf = new Wizard[100];
		for(int i = 0; i < Gandalf.length; i++){
			Gandalf[i] = new Wizard();
		}
		int i = 0;
		int c = 0;
		while(i < 100 && c < 100){
			Gandalf[i].attack(Gimli[c]);
			if(Gimli[c].isDead()){
				c++;
				if(c == Gimli.length){
					break;
				}
			}
			Gimli[c].attack(Gandalf[i]);
			if(Gandalf[i].isDead()){
					i++;
		}
			
			
		}
		int RemWiz = 100 - i;		
		int RemWar = 100 - c;
		if(c == 100){	
			System.out.println("Wizards won with " + RemWiz + " left in their army.");
		}
		else if(i == 100){	
			System.out.println("Warriors won with " + RemWar + " left in their army.");
		}
	}
}
