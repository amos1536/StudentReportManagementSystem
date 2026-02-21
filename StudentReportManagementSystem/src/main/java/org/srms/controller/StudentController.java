
package org.srms.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.srms.model.Student;
import org.srms.service.StudentService;

public class StudentController {

    @FXML private TextField regNoField;
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField emailField;
    @FXML private DatePicker dobPicker;
    @FXML private TextField departmentField;
    @FXML private DatePicker enrollmentDatePicker;

    @FXML private TableView<Student> studentTable;

    @FXML private TableColumn<Student, String> regNoColumn;
    @FXML private TableColumn<Student, String> firstNameColumn;
    @FXML private TableColumn<Student, String> lastNameColumn;
    @FXML private TableColumn<Student, String> emailColumn;
    @FXML private TableColumn<Student, String> departmentColumn;
    @FXML private TableColumn<Student, java.time.LocalDate> dobColumn;
    @FXML private TableColumn<Student, java.time.LocalDate> enrollmentDateColumn;

    private final StudentService studentService = new StudentService();

    @FXML
    public void initialize() {

        regNoColumn.setCellValueFactory(new PropertyValueFactory<>("registrationNumber"));
        firstNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        lastNameColumn.setCellValueFactory(new PropertyValueFactory<>("lastName"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        dobColumn.setCellValueFactory(new PropertyValueFactory<>("dateOfBirth"));
        departmentColumn.setCellValueFactory(new PropertyValueFactory<>("department"));
        enrollmentDateColumn.setCellValueFactory(new PropertyValueFactory<>("enrollmentDate"));

        studentTable.setOnMouseClicked(e -> fillFields());

        loadStudents();
    }

    private void fillFields() {
        Student s = studentTable.getSelectionModel().getSelectedItem();
        if (s != null) {
            regNoField.setText(s.getRegistrationNumber());
            firstNameField.setText(s.getFirstName());
            lastNameField.setText(s.getLastName());
            emailField.setText(s.getEmail());
            dobPicker.setValue(s.getDateOfBirth());
            departmentField.setText(s.getDepartment());
            enrollmentDatePicker.setValue(s.getEnrollmentDate());
        }
    }

    @FXML
    private void handleAddStudent() {

        if (regNoField.getText().isEmpty()) {
            showAlert("Registration Number is required");
            return;
        }

        Student s = new Student(null,
                regNoField.getText(),
                firstNameField.getText(),
                lastNameField.getText(),
                emailField.getText(),
                dobPicker.getValue(),
                departmentField.getText(),
                enrollmentDatePicker.getValue()
        );

        studentService.addStudent(s);
        clearFields();
        loadStudents();
    }

    @FXML
    private void handleUpdateStudent() {
        Student s = studentTable.getSelectionModel().getSelectedItem();
        if (s == null) { showAlert("Select a student first"); return; }

        s.setFirstName(firstNameField.getText());
        s.setLastName(lastNameField.getText());
        s.setEmail(emailField.getText());
        s.setDateOfBirth(dobPicker.getValue());
        s.setDepartment(departmentField.getText());
        s.setEnrollmentDate(enrollmentDatePicker.getValue());

        studentService.updateStudent(s);
        loadStudents();
    }

    @FXML
    private void handleDeleteStudent() {
        Student s = studentTable.getSelectionModel().getSelectedItem();
        if (s == null) { showAlert("Select a student first"); return; }
        studentService.deleteStudent(s.getRegistrationNumber());
        loadStudents();
    }

    private void loadStudents() {
        studentTable.getItems().setAll(studentService.getAllStudents());
    }

    private void clearFields() {
        regNoField.clear();
        firstNameField.clear();
        lastNameField.clear();
        emailField.clear();
        dobPicker.setValue(null);
        departmentField.clear();
        enrollmentDatePicker.setValue(null);
    }

    private void showAlert(String msg) {
        Alert a = new Alert(Alert.AlertType.WARNING);
        a.setContentText(msg);
        a.show();
    }
}
