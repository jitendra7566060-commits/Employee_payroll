package Employee_Payroll_System;

public class Main {
	/// Main class (entry point)
	//public class Main {
	    public static void main(String[] args) {

	        PayrollSystem payrollsystem = new PayrollSystem();

	        FullTimeEmployee emp1 = new FullTimeEmployee("Jitendra", 1, 70000.0);
	        PartTimeEmployee emp2 = new PartTimeEmployee("Akash", 2, 48, 100);

	        payrollsystem.addEmployee(emp1);
	        payrollsystem.addEmployee(emp2);

	        System.out.println("Initial Employee Details:");
	        payrollsystem.displayEmployees();

	        System.out.println("\nRemoving Employee with ID 2");
	        payrollsystem.removeEmployee(2);

	        System.out.println("\nRemaining Employees:");
	        payrollsystem.displayEmployees();
	    }
	}


