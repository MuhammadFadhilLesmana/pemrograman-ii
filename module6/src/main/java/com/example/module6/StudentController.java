package com.example.module6;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class StudentController {
    @FXML
    private TableView<Student> studentTable;
    @FXML
    private TableColumn<Student, String> studentIdCol;
    @FXML
    private TableColumn<Student, String> nameCol;
    @FXML
    public void initialize() {
        studentIdCol.setCellValueFactory(new PropertyValueFactory<>("studentId"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        ObservableList<Student> studentList = FXCollections.observableArrayList(
                new Student(1, "Muhammad Fadhil Lesmana", "2510817110006"),
                new Student(2, "Udin", "2510817720006"),
                new Student(3, "Ahmad Riyadhi", "251081890001"),
                new Student(4, "Abah Guru Itib", "2510817320013"),
                new Student(5, "Sora Otosumi", "2510817210231"),
                new Student(6, "Muhammad Noor", "2510817120255"),
                new Student(7, "Tatsuomi Asao", "2510817310039"),
                new Student(8, "Levisenak", "2510817220222"),
                new Student(9, "amranbasuki", "2510817110031"),
                new Student(10, "bunted", "2510817320149")
        );
        studentTable.setItems(studentList);
    }
}