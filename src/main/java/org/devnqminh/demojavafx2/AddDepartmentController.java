package org.devnqminh.demojavafx2;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.devnqminh.demojavafx2.pojo.Department;
import org.devnqminh.demojavafx2.repository.DepartmentRepository;

public class AddDepartmentController {

    @FXML
    private TextField deptNameField;
    private DepartmentRepository departmentRepository = new DepartmentRepository();
    public void saveDepartment(ActionEvent actionEvent) {
        String name = deptNameField.getText();
        Department department = new Department(name);
        departmentRepository.saveDepartment(department);
        Stage stage = (Stage) deptNameField.getScene().getWindow();
        stage.close();
    }
}
