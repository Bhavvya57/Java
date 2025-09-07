package assignment;

public class ReportGenerator {

	    public static void generateEmployeeReport(Employee emp, ExpenseService service) {
	        System.out.println("\nReport for " + emp.getName());
	        System.out.println("Total Expenses: " + service.calculateTotal(emp));
	    }

	    public static void generateDepartmentReport(Department dept, ExpenseService service) {
	        System.out.println("\nDepartment Report: " + dept.getDeptName());
	        for (Employee e : dept.getEmployees()) {
	            generateEmployeeReport(e, service);
	        }
	    }
	}


