package assignment;


	
	public class Expense {
	    private int expenseId;
	    private String type; 
	    private double amount;
	    private String status; 
	    private Employee requester;

	    public Expense(int expenseId, String type, double amount, Employee requester) {
	        this.expenseId = expenseId;
	        this.type = type;
	        this.amount = amount;
	        this.status = "SUBMITTED";
	        this.requester = requester;
	    }

	    
	    public int getExpenseId() { return expenseId; }
	    public String getType() { return type; }
	    public void setType(String type) { this.type = type; }
	    public double getAmount() { return amount; }
	    public Employee getRequester() { return requester; }
	    public String getStatus() { return status; }
	    protected void setStatus(String status) { this.status = status; }

	    public String toString() {
	        return "Expense ID: " + expenseId + "\n"
	             + "Type: " + type + "\n"
	             + "Amount: " + amount + "\n"
	             + "Status: " + status + "\n"
	             + "Requester: " + requester.getName();
	    }

	}


