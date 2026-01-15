package employeeComparator;

import java.util.Comparator;

public class salaryComparator implements Comparator<Employee>{
	
    public int compare(Employee e1, Employee e2) {
        Integer salary1 = e1.getSalary();
        Integer salary2 = e2.getSalary();

        return salary1.compareTo(salary2);
    
    
    
    }

}
