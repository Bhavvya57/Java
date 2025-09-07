package assignment;

	
	import java.util.*;

	public class ExpenseService {
	    private List<Expense> expenses = new ArrayList<>();

	
	    public void submit(Expense expense) {
	        expenses.add(expense);
	        System.out.println("Expense submitted: " + expense);
	    }

	    public void submit(Expense expense, String attachment) {
	        expenses.add(expense);
	        System.out.println("Expense submitted with attachment: " + attachment + " -> " + expense);
	    }

	    public void submit(Expense expense, String attachment, String costCenter) {
	        expenses.add(expense);
	        System.out.println("Expense submitted with attachment: " + attachment +
	                " and Cost Center: " + costCenter + " -> " + expense);
	    }

	   
	    public void approve(Expense expense, Manager manager) {
	        if (manager.approve(expense)) {
	            System.out.println("Approved by " + manager.getName());
	        } else {
	            System.out.println("Rejected by " + manager.getName());
	        }
	    }

	    public void reimburse(Expense expense) {
	        if (expense.getStatus().equals("APPROVED")) {
	            expense.setStatus("REIMBURSED");
	            System.out.println("Expense reimbursed: " + expense);
	        } else {
	            System.out.println("Cannot reimburse. Status: " + expense.getStatus());
	        }
	    }

	
	    public void listByStatus(String status) {
	        System.out.println("Expenses with status: " + status);
	        for (Expense e : expenses) {
	            if (e.getStatus().equals(status)) {
	                System.out.println(e);
	            }
	        }
	    }

	   
	    public double calculateTotal(Employee emp) {
	        double total = 0;
	        for (Expense e : expenses) {
	            if (e.getRequester().getEmpId() == emp.getEmpId()) {
	                total += e.getAmount();
	            }
	        }
	        return total;
	    }
	}


