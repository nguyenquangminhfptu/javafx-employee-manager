package org.devnqminh.demojavafx2.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.devnqminh.demojavafx2.pojo.Department;

import java.util.List;

public class DepartmentDao {
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("demoJavaFX2");
    public void saveDepartment(Department department) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(department);
        em.getTransaction().commit();
        em.close();
    }
    public List<Department> getAllDepartments() {
        EntityManager em = emf.createEntityManager();
        List<Department> departments = em.createQuery("SELECT d FROM Department d", Department.class).getResultList();
        em.close();
        return departments;
    }
}
