
package org.srms.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.srms.model.Course;
import org.srms.service.CourseService;

public class CourseController {

    @FXML private TextField courseCodeField;
    @FXML private TextField courseTitleField;
    @FXML private TextField creditsField;

    @FXML private TableView<Course> courseTable;
    @FXML private TableColumn<Course, String> courseCodeColumn;
    @FXML private TableColumn<Course, String> courseTitleColumn;
    @FXML private TableColumn<Course, Integer> creditsColumn;

    private final CourseService courseService = new CourseService();

    @FXML
    public void initialize() {

        courseCodeColumn.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
        courseTitleColumn.setCellValueFactory(new PropertyValueFactory<>("courseTitle"));
        creditsColumn.setCellValueFactory(new PropertyValueFactory<>("credits"));


        loadCourses();
    }

    @FXML
    private void handleAddCourse() {
        if (courseCodeField.getText().isEmpty() || courseTitleField.getText().isEmpty() || creditsField.getText().isEmpty()) {
            showAlert("Please fill all fields before adding a course.");
            return;
        }

        Course c = new Course(
                0,
                courseCodeField.getText(),
                courseTitleField.getText(),
                Integer.parseInt(creditsField.getText())
        );

        courseService.addCourse(c);
        clearFields();
        loadCourses();
    }

    @FXML
    private void handleUpdateCourse() {
        Course selected = courseTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setCourseTitle(courseTitleField.getText());
            selected.setCredits(Integer.parseInt(creditsField.getText()));
            courseService.updateCourse(selected);
            loadCourses();
        }
    }

    @FXML
    private void handleDeleteCourse() {
        Course selected = courseTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            courseService.deleteCourse(selected.getCourseCode());
            loadCourses();
        }
    }

    private void loadCourses() {
        courseTable.getItems().setAll(courseService.getAllCourses());
    }

    private void clearFields() {
        courseCodeField.clear();
        courseTitleField.clear();
        creditsField.clear();
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Validation Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}