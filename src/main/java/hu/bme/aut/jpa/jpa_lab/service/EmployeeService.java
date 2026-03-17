package hu.bme.aut.jpa.jpa_lab.service;

import hu.bme.aut.jpa.jpa_lab.repository.EmployeeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    EmployeeRepository employeeRepository;

    @Transactional
    public void printByNameAndJob(String name, String job) {
        employeeRepository.findByNameContainingIgnoreCaseAndJobContainingIgnoreCase(name, job).forEach(System.out::println);
    }

    @Transactional
    public void promoteBy(Long id) {
        employeeRepository.promoteSalaryById(id);
        employeeRepository.promoteJobTitle(id);
    }
}
