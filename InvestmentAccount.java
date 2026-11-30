package model;

public class InvestmentAccount extends Account implements InterestBearing {
    private static final double MONTHLY_INTEREST_RATE = 0.05; // 5%
    private static final double MIN_OPENING_BALANCE = 500.00;

    public InvestmentAccount(String accountNumber, double initialDeposit, String branch) {
        super(accountNumber, validateInitialDeposit(initialDeposit), branch);
    }

    private static double validateInitialDeposit(double amount) {
        if (amount < MIN_OPENING_BALANCE) {
            throw new IllegalArgumentException("Investment Account requires a minimum initial deposit of BWP 500.00.");
        }
        return amount;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > this.balance) {
            throw new IllegalArgumentException("Insufficient funds in Investment Account.");
        }
        this.balance -= amount;
    }

    @Override
    public double calculateInterest() {
        return this.balance * MONTHLY_INTEREST_RATE;
    }

    @Override
    public void applyMonthlyInterest() {
        this.balance += calculateInterest();
    }
}
