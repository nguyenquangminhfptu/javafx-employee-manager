package org.devnqminh.demojavafx2;

import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.devnqminh.demojavafx2.pojo.Department;
import org.devnqminh.demojavafx2.pojo.Employee;
import org.devnqminh.demojavafx2.repository.DepartmentRepository;
import org.devnqminh.demojavafx2.repository.EmployeeRepository;
import org.devnqminh.demojavafx2.repository.IDepartmentRepository;
import org.devnqminh.demojavafx2.repository.IEmployeeRepository;

import java.io.File;
import java.io.IOException;

public class HelloController {

    @FXML private TextField t1; // Employee name
    @FXML private TextField t3; // Salary

    @FXML private TableView<Employee> employeeTable;
    @FXML private TableColumn<Employee, Integer> colId;
    @FXML private TableColumn<Employee, String> colName;
    @FXML private TableColumn<Employee, String> colDept;
    @FXML private TableColumn<Employee, Double> colSalary;

    @FXML private ComboBox<Department> departmentComboBox;
    private final ObservableList<Department> departments = FXCollections.observableArrayList();
    private final IDepartmentRepository deptRepo = new DepartmentRepository();

    @FXML private ImageView employeeImageView;
    private String selectedImagePath; // lưu đường dẫn ảnh

    private final IEmployeeRepository repo = new EmployeeRepository();
    private final ObservableList<Employee> employees = FXCollections.observableArrayList();

    // ----------------- Khởi tạo -----------------
    @FXML
    public void initialize() {
        // Load departments vào combobox
        departments.setAll(deptRepo.getAllDepartments());
        departmentComboBox.setItems(departments);

        // Cấu hình cột bảng
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));

        // Hiển thị department name thay vì object
        colDept.setCellValueFactory(cellData ->
                new SimpleStringProperty(
                        cellData.getValue().getDepartment() != null
                                ? cellData.getValue().getDepartment().getName()
                                : ""
                )
        );

        // Load employees từ DB
        employees.setAll(repo.getAllEmployees());
        employeeTable.setItems(employees);

        // Khi click chọn row → load dữ liệu vào form
        employeeTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) {
                t1.setText(newSel.getName());
                t3.setText(String.valueOf(newSel.getSalary()));
                departmentComboBox.setValue(newSel.getDepartment());

                if (newSel.getImagePath() != null) {
                    employeeImageView.setImage(new Image("file:" + newSel.getImagePath()));
                } else {
                    employeeImageView.setImage(null);
                }
            }
        });
    }

    // ----------------- Chức năng CRUD -----------------
    public void saveEmployee(ActionEvent actionEvent) {
        try {
            // Kiểm tra dữ liệu đầu vào
            if (t1.getText().trim().isEmpty()) {
                System.err.println("Employee name is required!");
                return;
            }

            if (t3.getText().trim().isEmpty()) {
                System.err.println("Salary is required!");
                return;
            }

            Employee employee = new Employee();
            employee.setName(t1.getText().trim());
            employee.setSalary(Double.parseDouble(t3.getText().trim()));
            employee.setImagePath(selectedImagePath);
            if (departmentComboBox.getValue() == null) {
                System.err.println("Please select a department!");
                return;
            }

            repo.saveEmployee(employee);
            System.out.println("Employee saved successfully!");

            refreshTable();
            clearFields();
        } catch (NumberFormatException e) {
            System.err.println("Invalid salary format: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error saving employee: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void EditApp(ActionEvent actionEvent) {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setName(t1.getText());
            selected.setSalary(Double.parseDouble(t3.getText()));
            selected.setImagePath(selectedImagePath);
            selected.setDepartment(departmentComboBox.getValue());

            repo.updateEmployee(selected);
            refreshTable();
            clearFields();
        }
    }

    public void deleteEmployee(ActionEvent actionEvent) {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            repo.deleteEmployee(selected.getId());
            refreshTable();
            clearFields();
        }
    }

    public void exitApp(ActionEvent actionEvent) {
        Platform.exit();
    }

    // ----------------- Xử lý ảnh -----------------
    public void chooseImage(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Choose Employee Photo");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
        );
        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            selectedImagePath = file.getAbsolutePath();
            employeeImageView.setImage(new Image("file:" + selectedImagePath));
        }
    }

    // ----------------- Add Department -----------------
    public void openAddDepartmentWindow(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AddDepartment.fxml"));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle("Add Department");
            stage.setScene(new Scene(root));
            stage.showAndWait(); // chờ đóng cửa sổ

            // Reload combobox sau khi thêm mới
            departments.setAll(deptRepo.getAllDepartments());
            departmentComboBox.setItems(departments);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ----------------- Tiện ích -----------------
    private void refreshTable() {
        employees.setAll(repo.getAllEmployees());
        employeeTable.setItems(employees);
    }

    private void clearFields() {
        t1.clear();
        t3.clear();
        departmentComboBox.setValue(null);
        employeeImageView.setImage(null);
        selectedImagePath = null;
    }


}
