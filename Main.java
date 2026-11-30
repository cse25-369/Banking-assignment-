import controller.LoginController;
import javafx.application.Application;
import javafx.stage.Stage;
import view.LoginView;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        LoginView loginView = new LoginView();
        primaryStage.setScene(loginView.getScene(primaryStage));
        primaryStage.setTitle("BAC Banking System - Login");
        new LoginController(loginView, primaryStage);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
