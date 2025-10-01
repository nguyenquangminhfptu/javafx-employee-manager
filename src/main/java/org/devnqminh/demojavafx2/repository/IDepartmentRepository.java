package org.devnqminh.demojavafx2.repository;

import org.devnqminh.demojavafx2.pojo.Department;

import java.util.List;

public interface IDepartmentRepository {
    void saveDepartment(Department department);
    void updateDepartment(Department department);
    void deleteDepartment(int id);
    Department getDepartmentById(int id);
    List<Department> getAllDepartments();
}
