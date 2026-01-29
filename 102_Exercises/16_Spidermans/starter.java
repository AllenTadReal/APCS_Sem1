import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		
		Spiderman Tobey = new Spiderman("Tobey Maguire", 48, "Green Goblin");
		Spiderman Andrew = new Spiderman("Andrew Garfield", 40);
		Spiderman Tom = new Spiderman("Tom Holland");
		Spiderman Waltuh = new Spiderman();
		
		Andrew.setVillain("Electro");
		Tom.setAge(27);
		Tom.setVillain("The Vulture");
		Waltuh.setActor("Waltuh White");
		Waltuh.setAge(51);
		Waltuh.setVillain("Gustavo Fring");
		
		String x = Andrew.getActor();
		int xy = Andrew.getAge();
		String y = Andrew.getVillain();
		System.out.println(x + " " + xy + " " + y + " ");
		
		Andrew.fight();
		Andrew.printArt();
		
	}
}
