package org.devnqminh.demojavafx2.repository;

import org.devnqminh.demojavafx2.dao.EmployeeDao;
import org.devnqminh.demojavafx2.pojo.Employee;

import java.util.List;

public class EmployeeRepository implements IEmployeeRepository {

    EmployeeDao employeeDao = new EmployeeDao();
    public void saveEmployee(Employee employee){
        employeeDao.saveEmployee(employee);
    }

    @Override
    public void deleteEmployee(int employee) {
        employeeDao.deleteEmployee(employee);
    }

    @Override
    public void updateEmployee(Employee employee) {
        employeeDao.updateEmployee(employee);
    }
    @Override
    public List<Employee> getAllEmployees(){
        return employeeDao.getAllEmployees();
    }

}
