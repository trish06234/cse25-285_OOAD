package com.example.applebanksystem;

import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class Main extends Application {

    private Stage primaryStage;
    private UserAccount currentUser;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        switchScene("login_view.fxml", "Apple Banking System");
        stage.show();
    }

    public void switchScene(String fxmlFile, String title) {
        try {
            URL fxmlUrl = getClass().getResource(fxmlFile);
            if (fxmlUrl == null) {
                throw new IllegalStateException("FXML file not found on classpath: " + fxmlFile);
            }

            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            AppleBankUIController controller = new AppleBankUIController();
            loader.setController(controller);

            Parent root = loader.load();
            controller.setApp(this);

            primaryStage.setTitle(title);
            primaryStage.setScene(new Scene(root));
        } catch (Exception e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Scene Load Error");
            alert.setHeaderText("Could not load: " + fxmlFile);
            alert.setContentText(e.getMessage() != null ? e.getMessage() : e.toString());
            alert.showAndWait();
        }
    }

    public UserAccount getCurrentUser() {
        return currentUser;
    }

    public void setCurrentUser(UserAccount currentUser) {
        this.currentUser = currentUser;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
