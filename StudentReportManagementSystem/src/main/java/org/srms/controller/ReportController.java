package org.srms.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.srms.model.Report;
import org.srms.repository.ReportRepository;

public class ReportController {

    @FXML private TableView<Report> reportTable;
    @FXML private TableColumn<Report, String> regNoColumn;
    @FXML private TableColumn<Report, String> studentNameColumn;
    @FXML private TableColumn<Report, String> courseCodeColumn;
    @FXML private TableColumn<Report, String> courseTitleColumn;
    @FXML private TableColumn<Report, String> gradeColumn;

    private final ReportRepository repository = new ReportRepository();

    @FXML
    public void initialize() {
        regNoColumn.setCellValueFactory(new PropertyValueFactory<>("registrationNumber"));
        studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        courseCodeColumn.setCellValueFactory(new PropertyValueFactory<>("courseCode"));
        courseTitleColumn.setCellValueFactory(new PropertyValueFactory<>("courseTitle"));
        gradeColumn.setCellValueFactory(new PropertyValueFactory<>("grade"));

        loadReport();
    }

    private void loadReport() {
        ObservableList<Report> data = FXCollections.observableArrayList(repository.getReportData());
        reportTable.setItems(data);
    }
}