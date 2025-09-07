package assignment;
import java.util.*;
public class Department {
	    private int deptId;
	    private String deptName;
	    private Manager manager;
	    private List<Employee> employees = new ArrayList<>();

	    public Department(int deptId, String deptName, Manager manager) {
	        this.deptId = deptId;
	        this.deptName = deptName;
	        this.manager = manager;
	    }

	    public void addEmployee(Employee e) { employees.add(e); }
	    public List<Employee> getEmployees() { return employees; }
	    public String getDeptName() { return deptName; }
	}
