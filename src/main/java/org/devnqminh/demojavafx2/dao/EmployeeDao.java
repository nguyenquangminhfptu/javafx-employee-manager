package org.devnqminh.demojavafx2.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.devnqminh.demojavafx2.pojo.Employee;

import java.util.List;

public class EmployeeDao {
    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("demoJavaFX2");
    public void saveEmployee(Employee employee) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(employee);
        em.getTransaction().commit();
        em.close();
    }

    public void deleteEmployee(int id) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        Employee emp = em.find(Employee.class, id);
        if (emp != null) {
            em.remove(emp);
        }
        em.getTransaction().commit();
        em.close();
    }
    public void updateEmployee(Employee employee) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(employee);
        em.getTransaction().commit();
        em.close();
    }

    public List<Employee> getAllEmployees() {
        EntityManager em = emf.createEntityManager();
        List<Employee> list = em.createQuery(
                "SELECT e FROM Employee e LEFT JOIN FETCH e.department", Employee.class
        ).getResultList();
        em.close();
        return list;
    }

}
