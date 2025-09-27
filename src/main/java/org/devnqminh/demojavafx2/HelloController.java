package org.devnqminh.demojavafx2;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import org.devnqminh.demojavafx2.pojo.Employee;
import org.devnqminh.demojavafx2.repository.EmployeeRepository;
import org.devnqminh.demojavafx2.repository.IEmployeeRepository;

public class HelloController {


    @FXML
    private TextField t1;
    @FXML
    private TextField t2;
    @FXML
    private TextField t3;

    @FXML
    private TableView<Employee> employeeTable;

    @FXML
    private TableColumn<Employee, Integer> colId;

    @FXML
    private TableColumn<Employee, String> colName;

    @FXML
    private TableColumn<Employee, String> colDept;

    @FXML
    private TableColumn<Employee, Double> colSalary;

    // ObservableList để chứa dữ liệu hiển thị
    private ObservableList<Employee> employees = FXCollections.observableArrayList();




    IEmployeeRepository repo = new EmployeeRepository();
    public void saveEmployee(ActionEvent actionEvent) {
        Employee employee = new Employee();
        employee.setName(t1.getText());
        employee.setDepartment(t2.getText());
        employee.setSalary(Double.parseDouble(t3.getText()));
        repo.saveEmployee(employee);

        employees.setAll(repo.getAllEmployees()); // refresh
        employeeTable.setItems(employees);
    }

    public void exitApp(ActionEvent actionEvent) {
        Platform.exit();
    }

    public void deleteEmployee(ActionEvent actionEvent) {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            repo.deleteEmployee(selected.getId()); // xóa theo ID
            employees.setAll(repo.getAllEmployees()); // refresh bảng
            clearFields();
        }
    }

    public void EditApp(ActionEvent actionEvent) {
        Employee selected = employeeTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setName(t1.getText());
            selected.setDepartment(t2.getText());
            selected.setSalary(Double.parseDouble(t3.getText()));
            repo.updateEmployee(selected);
            employees.setAll(repo.getAllEmployees()); // refresh bảng
            clearFields();
        }
    }

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colDept.setCellValueFactory(new PropertyValueFactory<>("department"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));

        employees.setAll(repo.getAllEmployees());   // lấy dữ liệu từ DB
        employeeTable.setItems(employees); // đưa vào TableView


        System.out.println("Employees loaded: " + employees.size());
        for (Employee e : employees) {
            System.out.println(e.getId() + " - " + e.getName());
        }

        // 🟢 Khi click vào row → load dữ liệu vào textfield
        employeeTable.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                t1.setText(newSelection.getName());
                t2.setText(newSelection.getDepartment());
                t3.setText(String.valueOf(newSelection.getSalary()));
            }
        });
    }

    private void clearFields() {
        t1.clear();
        t2.clear();
        t3.clear();
    }

}
