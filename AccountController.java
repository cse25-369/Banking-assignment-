package controller;

import model.Account;
import view.AccountView;

public class AccountController {
    private AccountView view;
    private Account currentAccount;

    public AccountController(AccountView view, Account currentAccount) {
        this.view = view;
        this.currentAccount = currentAccount;
        initController();
    }

    private void initController() {
        view.getDepositButton().setOnAction(e -> {
            try {
                double amount = Double.parseDouble(view.getAmountInput());
                currentAccount.deposit(amount);
                view.setBalanceText("Current Balance: BWP " + currentAccount.getBalance());
                view.setFeedbackText("Successfully deposited BWP " + amount, false);
                view.clearAmountField();
            } catch (NumberFormatException ex) {
                view.setFeedbackText("Please enter a valid numeric amount.", true);
            } catch (Exception ex) {
                view.setFeedbackText(ex.getMessage(), true);
            }
        });

        view.getWithdrawButton().setOnAction(e -> {
            try {
                double amount = Double.parseDouble(view.getAmountInput());
                currentAccount.withdraw(amount);
                view.setBalanceText("Current Balance: BWP " + currentAccount.getBalance());
                view.setFeedbackText("Successfully withdrew BWP " + amount, false);
                view.clearAmountField();
            } catch (NumberFormatException ex) {
                view.setFeedbackText("Please enter a valid numeric amount.", true);
            } catch (Exception ex) {
                view.setFeedbackText(ex.getMessage(), true);
            }
        });
    }
}
