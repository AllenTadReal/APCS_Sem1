
import pkg.*;
import java.util.Scanner;
import java.util.Random;

class starter {
	public static void main(String args[]) {
		Employee michael = new Employee();
		michael.employeeToString();
		
		Employee Dwight = new Employee(1987, "Dwight", "Schrute", 4416.66);
		int raise1 = 3;
		Dwight.raiseSalary(raise1);
		double newWage = Dwight.getSalary();
		newWage = newWage * 100;
		newWage = (int)(newWage);
		newWage = newWage / 100; 
		Dwight.setSalary(newWage);
		double annual1 = Dwight.getAnnualSalary();
		annual1 = annual1 * 100;
		annual1 = (int)(annual1);
		annual1 = annual1 / 100;
		Dwight.employeeToString();
		System.out.println("Annual Salary: " + annual1);
		
		
		Employee Jim = new Employee(2474, "Jim", "Halpert", 4416.66);
		int raise2 = 4;
		Jim.raiseSalary(raise2);
		double newWage2 = Jim.getSalary();
		newWage2 = newWage2 * 100;
		newWage2 = (int)(newWage2);
		newWage2 = newWage2 / 100; 
		Jim.setSalary(newWage2);
		
		double annual2 = Jim.getAnnualSalary();
		annual2 = annual2 * 100;
		annual2 = (int)(annual2);
		annual2 = annual2 / 100;
		Jim.employeeToString();
		System.out.println(annual1);
		System.out.println("Annual Salary: " + annual2);
		
		Employee Pam = new Employee(2011, "Pam", "Beesly", 2250);
		int raise3 = 5;
		double newWage3 = Pam.getSalary();
		newWage3 = newWage3 * 100;
		newWage3 = (int)(newWage3);
		newWage3 = newWage3 / 100; 
		Pam.setSalary(newWage3);
		Pam.raiseSalary(raise3);
		Pam.employeeToString();
		
		double annual3 = Pam.getAnnualSalary();
		annual3 = annual2 * 100;
		annual3 = (int)(annual3);
		annual3 = annual3 / 100;
		Pam.employeeToString();
		System.out.println(annual1);
		System.out.println("Annual Salary: " + annual3);
		
		
		Employee Walter = new Employee(1347, "Walter", "White", 3565.43);
		int raise4 = 6;
		Walter.raiseSalary(raise4);
		double newWage4 = Walter.getSalary();
		newWage4 = newWage4 * 100;
		newWage4 = (int)(newWage4);
		newWage4 = newWage4 / 100; 
		Walter.setSalary(newWage4);
		double annual4 = Walter.getAnnualSalary();
		annual4 = annual2 * 100;
		annual4 = (int)(annual4);
		annual4 = annual4 / 100;
		Walter.employeeToString();
			System.out.println("Annual Salary: " + annual4);
		
		
		

		
	}
}
