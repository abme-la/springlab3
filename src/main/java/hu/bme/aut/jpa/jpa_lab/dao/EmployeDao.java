package hu.bme.aut.jpa.jpa_lab.dao;

import hu.bme.aut.jpa.jpa_lab.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Repository
public class EmployeDao {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public Employee create(Employee employee) {
        em.persist(employee);
        return  employee;
    }
}
