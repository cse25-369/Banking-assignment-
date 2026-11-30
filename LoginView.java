package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {
    private TextField customerIdField;
    private PasswordField passwordField;
    private Button loginButton;
    private Label statusLabel;

    public Scene getScene(Stage stage) {
        Label titleLabel = new Label("BAC Banking System - Login");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        customerIdField = new TextField();
        customerIdField.setPromptText("Enter Customer ID");

        passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");

        loginButton = new Button("Login");
        loginButton.setMaxWidth(Double.MAX_VALUE);

        statusLabel = new Label();
        statusLabel.setStyle("-fx-text-fill: red;");

        VBox layout = new VBox(12, titleLabel, customerIdField, passwordField, loginButton, statusLabel);
        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.CENTER);

        return new Scene(layout, 350, 280);
    }

    public String getCustomerId() { return customerIdField.getText(); }
    public String getPassword() { return passwordField.getText(); }
    public Button getLoginButton() { return loginButton; }
    public void setStatusMessage(String message) { statusLabel.setText(message); }
}
