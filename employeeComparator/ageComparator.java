package employeeComparator;


import java.util.Comparator;



public class ageComparator implements Comparator<Employee>{


    public int compare(Employee e1, Employee e2) {
        Integer age1 = e1.getAge();
        Integer age2 = e2.getAge();

        return age1.compareTo(age2);
    }
	
	
	
	
	
	
}
