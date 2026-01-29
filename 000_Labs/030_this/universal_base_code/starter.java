import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static String randName(){
		int rand = (int)(Math.random()*7);
		switch(rand){
			case 0: return "Dopey"; 
			case 1: return "Bashful";
			case 2: return "Grumpy";
			case 3: return "Sleepy";
			case 4: return "Sneezy";
			case 5: return "Happy";
			case 6: return "Doc";
            default: return "Happy";
		}
	}

	public static void main(String args[]) {
		
		PooleDwarf test = new PooleDwarf();
		PooleDwarf dwarf1 = new PooleDwarf(randName(), (int)(Math.random() * (10 - 1) + 1)); 
		PooleDwarf dwarf2 = new PooleDwarf(randName(), (int)(Math.random() * (10 - 1) + 1)); 
		PooleDwarf dwarf3 = new PooleDwarf(randName(), (int)(Math.random() * (10 - 1) + 1)); 
		PooleDwarf dwarf4 = new PooleDwarf(randName(), (int)(Math.random() * (10 - 1) + 1)); 
		PooleDwarf dwarf5 = new PooleDwarf(randName(), (int)(Math.random() * (10 - 1) + 1)); 
		PooleDwarf dwarf6 = new PooleDwarf(randName(), (int)(Math.random() * (10 - 1) + 1)); 
		PooleDwarf dwarf7 = new PooleDwarf(randName(), (int)(Math.random() * (10 - 1) + 1)); 
		
		String namealang = dwarf1.getName();
		int counter = 0;
		int a = 2;
		
		while(a <= 2){
			if(dwarf2.isSameName(namealang)){
				counter++;
			}
			else if(dwarf3.isSameName(namealang)){
				counter++;
			}
			if(dwarf4.isSameName(namealang)){
				counter++;
			}
			if(dwarf5.isSameName(namealang)){
				counter++;
			}
			if(dwarf6.isSameName(namealang)){
				counter++;
			}
			if(dwarf7.isSameName(namealang)){
				counter++;
			}
			a++;
		}
		
		System.out.println(namealang + " was the name with " + counter +  " matches!");
	}
}
