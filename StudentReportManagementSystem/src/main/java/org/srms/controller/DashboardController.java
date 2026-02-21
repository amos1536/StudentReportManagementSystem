package org.srms.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;

public class DashboardController {

    @FXML private Button studentBtn;
    @FXML private Button courseBtn;
    @FXML private Button enrollmentBtn;
    @FXML private Button gradeBtn;
    @FXML private Button reportBtn;


    @FXML
    private void openStudentModule() {
        loadView("/Student.fxml", "Student Management");
    }

    @FXML
    private void openCourseModule() {
        loadView("/Course.fxml", "Course Management");
    }

    @FXML
    private void openEnrollmentModule() {
        loadView("/Enrollment.fxml", "Enrollment Management");
    }

    @FXML
    private void openGradeModule() {
        loadView("/Grade.fxml", "Grade Management");
    }

    @FXML
    private void openReportModule() {
        loadView("/Report.fxml", "Reports");
    }


    private void loadView(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}