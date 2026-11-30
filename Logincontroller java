package controller;

import javafx.stage.Stage;
import view.AccountView;
import view.LoginView;

public class LoginController {
    private LoginView view;
    private Stage stage;

    public LoginController(LoginView view, Stage stage) {
        this.view = view;
        this.stage = stage;
        initController();
    }

    private void initController() {
        view.getLoginButton().setOnAction(e -> {
            String customerId = view.getCustomerId();
            String password = view.getPassword();

            if (customerId.isEmpty() || password.isEmpty()) {
                view.setStatusMessage("Please enter both Customer ID and Password.");
            } else {
                AccountView accountView = new AccountView();
                stage.setScene(accountView.getScene());
                stage.setTitle("BAC Banking System - Dashboard");
            }
        });
    }
}
