package org.devnqminh.demojavafx2.repository;

import org.devnqminh.demojavafx2.dao.DepartmentDao;
import org.devnqminh.demojavafx2.pojo.Department;

import java.util.List;

public class DepartmentRepository implements IDepartmentRepository {

    DepartmentDao departmentDao = new DepartmentDao();




    @Override
    public void saveDepartment(Department department) {
        departmentDao.saveDepartment(department);
    }


    @Override
    public void updateDepartment(Department department) {

    }

    @Override
    public void deleteDepartment(int id) {

    }

    @Override
    public Department getDepartmentById(int id) {
        return null;
    }

    @Override
    public List<Department> getAllDepartments() {
        return departmentDao.getAllDepartments();
    }
}
