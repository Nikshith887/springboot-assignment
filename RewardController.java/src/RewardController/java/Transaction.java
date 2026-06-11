package RewardController.java;



import java.time.LocalDate;

public class Transaction {

    private Long transactionId;
    private Long customerId;
    private String customerName;
    private Double amount;
    private LocalDate transactionDate;

    public Transaction() {
    }

    public Transaction(Long transactionId,
                       Long customerId,
                       String customerName,
                       Double amount,
                       LocalDate transactionDate) {
        this.transactionId = transactionId;
        this.customerId = customerId;
        this.customerName = customerName;
        this.amount = amount;
        this.transactionDate = transactionDate;
    }

	public Object getCustomerName() {
		// TODO Auto-generated method stub
		return null;
	}

    // Generate Getters and Setters
}