package org.devnqminh.demojavafx2.repository;

import org.devnqminh.demojavafx2.pojo.Employee;

import java.util.List;

public interface IEmployeeRepository {
    public void saveEmployee(Employee employee);
    public void deleteEmployee(int employee);
    public void updateEmployee(Employee employee);
    public List<Employee> getAllEmployees();
}
