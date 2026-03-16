package hu.bme.aut.jpa.jpa_lab.dao;

import hu.bme.aut.jpa.jpa_lab.model.Employee;

import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public class EmployeDao extends AbstractDao<Employee> {

	@Override
	protected Class<Employee> getManagedClass() {
		return Employee.class;
	}

	public List<Employee> findByCriteria(String searchString, int minimumSalary, int maximumSalary) {
		return em.createQuery(
				"SELECT e FROM Employee e WHERE e.salary BETWEEN :min AND :max AND LOWER(e.name) LIKE CONCAT('%',LOWER(:str),'%')",
				getManagedClass()).setParameter("min", minimumSalary).setParameter("max", maximumSalary)
				.setParameter("str", searchString).getResultList();
	}
}
