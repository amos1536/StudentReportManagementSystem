package org.srms;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.srms.config.DatabaseConfig;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {
        try {
            // Load Dashboard.fxml
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/Dashboard.fxml"));
            Parent root = loader.load();

            primaryStage.setTitle("Student Records Management System - Dashboard");
            primaryStage.setScene(new Scene(root, 800, 600));
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        // Step 1: Initialize DB before UI
        DatabaseConfig.initializeDatabase();

        // Step 2: Launch JavaFX application
        launch(args);
    }
}