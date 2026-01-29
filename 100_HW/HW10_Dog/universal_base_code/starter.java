import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dog name?");
		String dawgname = sc.nextLine();
		
		System.out.println("What age should " + dawgname + " be?");
		int dawgage = sc.nextInt();
		
		
		Dog woof = new Dog(dawgname, dawgage);
		String WoofName = woof.getName();
		int WoofAge = woof.getAge();
		String WoofBreed = woof.getBreed();
		System.out.println(WoofName + " is a " + WoofBreed + " that is " + WoofAge + " years old!");
		
		Dog ruff = new Dog("Shlawg", "Chocolate Labrador Retriever");
		String RuffName = ruff.getName();
		int RuffAge = ruff.getAge();
		String RuffBreed = ruff.getBreed();
		System.out.println(RuffName + " is a " + RuffBreed + " that is " + RuffAge + " years old!");
		
		
		boolean SleepyWoof = woof.isSleeping();
		
		if(SleepyWoof == true){
			System.out.println(WoofName + " is sleeping! Don't wake " + WoofName + " up!");
		}
		else if(SleepyWoof == false){
			System.out.println(WoofName + " is awake!");
			woof.bark();
		}
		
		
		boolean SleepyRuff = ruff.isSleeping();
		
		if((SleepyRuff == true) && (SleepyWoof == false)){
			System.out.println(RuffName + " hears " + WoofName);
			ruff.bark();
		}
		else if((SleepyRuff == false) && (SleepyWoof == false)){
			System.out.println(RuffName + " hears " + WoofName);
			ruff.bark();
		}
		else if((SleepyRuff == true) && (SleepyWoof == true)){
			System.out.println(RuffName + " is sleeping! Don't wake " + RuffName + " up!");
		}
		else{
			System.out.println(RuffName + " is awake!");
		}



	}
}
