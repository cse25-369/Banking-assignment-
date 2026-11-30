package model;

public class ChequeAccount extends Account {
    private String employerName;
    private String companyAddress;

    public ChequeAccount(String accountNumber, double initialBalance, String branch, String employerName, String companyAddress) {
        super(accountNumber, initialBalance, branch);
        if (employerName == null || employerName.trim().isEmpty() || 
            companyAddress == null || companyAddress.trim().isEmpty()) {
            throw new IllegalArgumentException("Employment details (Company Name & Address) are required for a Cheque Account.");
        }
        this.employerName = employerName;
        this.companyAddress = companyAddress;
    }

    public String getEmployerName() { return employerName; }
    public String getCompanyAddress() { return companyAddress; }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient funds in Cheque Account.");
        }
        this.balance -= amount;
    }
}
