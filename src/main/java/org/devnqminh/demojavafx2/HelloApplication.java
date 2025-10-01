package org.devnqminh.demojavafx2;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.devnqminh.demojavafx2.pojo.Employee;
import org.devnqminh.demojavafx2.repository.EmployeeRepository;
import org.devnqminh.demojavafx2.repository.IEmployeeRepository;

import java.awt.event.ActionEvent;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        stage.setTitle("Hello Employee!");
        stage.setScene(scene);
        stage.show();
    }
}
