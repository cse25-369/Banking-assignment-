package view;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class AccountView {
    private Label welcomeLabel;
    private ComboBox<String> accountSelector;
    private Label balanceLabel;
    private TextField amountField;
    private Button depositButton;
    private Button withdrawButton;
    private Button applyInterestButton;
    private Label feedbackLabel;

    public Scene getScene() {
        welcomeLabel = new Label("Customer Dashboard");
        welcomeLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        accountSelector = new ComboBox<>();
        accountSelector.setPromptText("Select Account");
        accountSelector.setMaxWidth(Double.MAX_VALUE);

        balanceLabel = new Label("Current Balance: BWP 0.00");
        balanceLabel.setStyle("-fx-font-size: 14px;");

        amountField = new TextField();
        amountField.setPromptText("Enter Amount (BWP)");

        depositButton = new Button("Deposit");
        withdrawButton = new Button("Withdraw");
        applyInterestButton = new Button("Calculate & Apply Interest");

        HBox actionButtons = new HBox(10, depositButton, withdrawButton);
        feedbackLabel = new Label();

        VBox layout = new VBox(12,
                welcomeLabel,
                new Label("Select Account:"), accountSelector,
                balanceLabel,
                new Label("Transaction Amount:"), amountField,
                actionButtons,
                applyInterestButton,
                feedbackLabel
        );
        layout.setPadding(new Insets(20));

        return new Scene(layout, 420, 380);
    }

    public ComboBox<String> getAccountSelector() { return accountSelector; }
    public String getAmountInput() { return amountField.getText(); }
    public Button getDepositButton() { return depositButton; }
    public Button getWithdrawButton() { return withdrawButton; }
    public Button getApplyInterestButton() { return applyInterestButton; }
    public void setWelcomeText(String text) { welcomeLabel.setText(text); }
    public void setBalanceText(String text) { balanceLabel.setText(text); }
    public void setFeedbackText(String text, boolean isError) {
        feedbackLabel.setStyle(isError ? "-fx-text-fill: red;" : "-fx-text-fill: green;");
        feedbackLabel.setText(text);
    }
    public void clearAmountField() { amountField.clear(); }
}
