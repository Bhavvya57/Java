package assignment;

public class Main {
    public static void main(String[] args) {

        
        Manager mgr = new Manager(1, "Andriya", "Finance", "alice@corp.com", 5000);


        Employee emp1 = new Employee(2, "Regina", "Finance", "bob@corp.com");
        Employee emp2 = new Employee(3, "Marry", "Finance", "charlie@corp.com");

        
        Department financeDept = new Department(101, "Finance Department", mgr);
        financeDept.addEmployee(emp1);
        financeDept.addEmployee(emp2);

        
        ExpenseService service = new ExpenseService();

     
        Expense e1 = new Expense(1001, "Travel", 2000, emp1);
        Expense e2 = new Expense(1002, "Meals", 6000, emp2);
        Expense e3 = new Expense(1003, "Travel", 4000, emp1);

        service.submit(e1);
        service.submit(e2, "mealreceipt.pdf");
        service.submit(e3, "ticket.pdf", "CostCenter-123");

        service.approve(e1, mgr);
        service.approve(e2, mgr);
        service.approve(e3, mgr);


        service.reimburse(e1);
        service.reimburse(e2);

        
        System.out.println("\n=== Approved Expenses ===");
        service.listByStatus("APPROVED");

       
        System.out.println("\n=== Reimbursed Expenses ===");
        service.listByStatus("REIMBURSED");

    
        ReportGenerator.generateEmployeeReport(emp1, service);
        ReportGenerator.generateDepartmentReport(financeDept, service);
    }
}



