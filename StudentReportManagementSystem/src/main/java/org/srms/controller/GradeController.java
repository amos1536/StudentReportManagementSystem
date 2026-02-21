
package org.srms.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.srms.model.Grade;
import org.srms.service.GradeService;

import java.time.LocalDate;

public class GradeController {

    @FXML private TextField studentIdField;
    @FXML private TextField courseIdField;
    @FXML private TextField gradeValueField;
    @FXML private DatePicker dateRecordedPicker;

    @FXML private TableView<Grade> gradeTable;
    @FXML private TableColumn<Grade, Integer> idColumn;
    @FXML private TableColumn<Grade, Long> studentIdColumn;
    @FXML private TableColumn<Grade, Long> courseIdColumn;
    @FXML private TableColumn<Grade, String> gradeValueColumn;
    @FXML private TableColumn<Grade, LocalDate> dateRecordedColumn;

    private final GradeService gradeService = new GradeService();

    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        studentIdColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        courseIdColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));
        gradeValueColumn.setCellValueFactory(new PropertyValueFactory<>("gradeValue"));
        dateRecordedColumn.setCellValueFactory(new PropertyValueFactory<>("dateRecorded"));

        loadGrades();
    }

    @FXML
    private void handleAddGrade() {
        Grade g = new Grade(0,
                Long.parseLong(studentIdField.getText()),
                Long.parseLong(courseIdField.getText()),
                gradeValueField.getText(),
                dateRecordedPicker.getValue() != null ? dateRecordedPicker.getValue() : LocalDate.now());

        gradeService.addGrade(g);
        clearFields();
        loadGrades();
    }

    @FXML
    private void handleUpdateGrade() {
        Grade selected = gradeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setGradeValue(gradeValueField.getText());
            selected.setDateRecorded(dateRecordedPicker.getValue());
            gradeService.updateGrade(selected);
            loadGrades();
        }
    }

    @FXML
    private void handleDeleteGrade() {
        Grade selected = gradeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            gradeService.deleteGrade(selected.getId());
            loadGrades();
        }
    }

    private void loadGrades() {
        gradeTable.getItems().setAll(gradeService.getAllGrades());
    }

    private void clearFields() {
        studentIdField.clear();
        courseIdField.clear();
        gradeValueField.clear();
        dateRecordedPicker.setValue(null);
    }
}