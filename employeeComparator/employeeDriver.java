package employeeComparator;

import java.util.Arrays;

public class employeeDriver {
	
	
	/**
	 * Main method
	 * @param args
	 */
	public static void main(String[] args)
	{
		Employee[] employees = new Employee[5];
		
		employees[0] = new Employee("Joe", 97, 75);
		employees[1] = new Employee("James", 80, 80);
		employees[2] = new Employee("Jack", 75, 94);
		employees[3] = new Employee("Jolene", 95, 85);
		employees[4] = new Employee("John", 85, 75);
		
		//output students before sort
		for (int i=0; i<employees.length; i++)
			System.out.println(employees[i]);
		
		Arrays.sort(employees, new ageComparator());
		
		//output employees after sorting by age
		System.out.println();
		System.out.println("Order of employees after sorting by age:");
		for (int i=0; i<employees.length; i++)
			System.out.println(employees[i]);
		
		Arrays.sort(employees, new salaryComparator());
		
		//output employees after sorting by salary
		System.out.println();
		System.out.println("Order of employees after sorting by salary:");
		for (int i=0; i<employees.length; i++)
			System.out.println(employees[i]);
		
		//include code to sort by name in alphabetical order IF age and salary are the same
		Arrays.sort(employees, new nameComparator());
		
		//output employees after sorting by name
		System.out.println();
		System.out.println("Order of employees after sorting by name:");
		for (int i=0; i<employees.length; i++)
			System.out.println(employees[i]);
		
	}
}