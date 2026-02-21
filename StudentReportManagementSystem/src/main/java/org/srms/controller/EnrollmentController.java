
package org.srms.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.srms.model.Enrollment;
import org.srms.service.EnrollmentService;

import java.time.LocalDate;

public class EnrollmentController {

    @FXML private TextField studentIdField;
    @FXML private TextField courseIdField;
    @FXML private DatePicker enrollmentDatePicker;
    @FXML private TableView<Enrollment> enrollmentTable;

    @FXML private TableColumn<Enrollment, Integer> idColumn;
    @FXML private TableColumn<Enrollment, Integer> studentIdColumn;
    @FXML private TableColumn<Enrollment, Integer> courseIdColumn;
    @FXML private TableColumn<Enrollment, LocalDate> enrollmentDateColumn;

    private final EnrollmentService enrollmentService = new EnrollmentService();

    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        studentIdColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        courseIdColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        enrollmentDateColumn.setCellValueFactory(new PropertyValueFactory<>("enrollmentDate"));


        loadEnrollments();
    }

    @FXML
    private void handleAddEnrollment() {
        try {
            int studentId = Integer.parseInt(studentIdField.getText());
            int courseId = Integer.parseInt(courseIdField.getText());
            LocalDate date = enrollmentDatePicker.getValue() != null ? enrollmentDatePicker.getValue() : LocalDate.now();

            Enrollment e = new Enrollment(studentId, courseId, date);
            enrollmentService.addEnrollment(e);

            clearFields();
            loadEnrollments();
        } catch (NumberFormatException ex) {
            showAlert("Student ID and Course ID must be valid integers.");
        }
    }

    @FXML
    private void handleUpdateEnrollment() {
        Enrollment selected = enrollmentTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setStudentId(Integer.parseInt(studentIdField.getText()));
            selected.setCourseId(Integer.parseInt(courseIdField.getText()));
            selected.setEnrollmentDate(enrollmentDatePicker.getValue());

            enrollmentService.updateEnrollment(selected);
            loadEnrollments();
        } else {
            showAlert("Please select an enrollment to update.");
        }
    }

    @FXML
    private void handleDeleteEnrollment() {
        Enrollment selected = enrollmentTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            enrollmentService.deleteEnrollment(selected.getId());
            loadEnrollments();
        } else {
            showAlert("Please select an enrollment to delete.");
        }
    }

    private void loadEnrollments() {
        enrollmentTable.getItems().setAll(enrollmentService.getAllEnrollments());
    }

    private void clearFields() {
        studentIdField.clear();
        courseIdField.clear();
        enrollmentDatePicker.setValue(null);
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Validation Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
