package model;

public class SavingsAccount extends Account implements InterestBearing {
    private static final double MONTHLY_INTEREST_RATE = 0.0005; // 0.05%

    public SavingsAccount(String accountNumber, double initialBalance, String branch) {
        super(accountNumber, initialBalance, branch);
    }

    @Override
    public void withdraw(double amount) {
        throw new UnsupportedOperationException("Withdrawals are not permitted from a Savings Account.");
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
