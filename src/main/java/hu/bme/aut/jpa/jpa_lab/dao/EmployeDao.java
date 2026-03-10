package hu.bme.aut.jpa.jpa_lab.dao;

import hu.bme.aut.jpa.jpa_lab.model.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Repository
public class EmployeDao {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public Employee create(Employee employee) {
        em.persist(employee);
        return  employee;
    }

    @Transactional
    public Employee update(Employee employee) {
        return em.merge(employee);
    }

    public Employee findById(Long id) {
        return em.find(Employee.class, id);
    }

    @Transactional
    public void deleteById(Long id) {
        //em.remove(findById(id));
        //em.createQuery("DELETE FROM Employee e WHERE e.id = :id").setParameter("id", id).executeUpdate();
        em.createNamedQuery("Employee.deleteById").setParameter("id",id).executeUpdate();
    }

    public List<Employee> findAll() {
        return em.createQuery("SELECT e FROM Employee e", Employee.class).getResultList();
        //CriteriaBuilder cb = em.getCriteriaBuilder();
        //CriteriaBuilder<Employee> cq = cb.createQuery(Employee.class);
    }
}
