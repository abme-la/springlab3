package hu.bme.aut.jpa.jpa_lab.dao;

import hu.bme.aut.jpa.jpa_lab.model.Employee;

public class EmployeDao extends AbstractDao<Employee> {

    @Override
    protected Class<Employee> getManagedClass() {
        return Employee.class;
    }
}
