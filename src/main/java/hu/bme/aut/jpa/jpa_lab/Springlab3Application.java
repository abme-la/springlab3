package hu.bme.aut.jpa.jpa_lab;

import hu.bme.aut.jpa.jpa_lab.dao.CompanyDao;
import hu.bme.aut.jpa.jpa_lab.dao.EmployeDao;
import hu.bme.aut.jpa.jpa_lab.model.Company;
import hu.bme.aut.jpa.jpa_lab.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDateTime;
import java.util.List;

@SpringBootApplication
public class Springlab3Application implements CommandLineRunner {
    @Autowired
    private EmployeDao employeeDao;
    @Autowired
    private CompanyDao companyDao;

    static void main(String[] args) {
        SpringApplication.run(Springlab3Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        /*Employee employee =
                new Employee(null, "Cserepes Virág",
                        "HR advisor", 420_000,
                        LocalDateTime.of(2026, 1, 1,
                                8, 0, 0));
        employee = employeeDao.create(employee);
        System.out.println(employeeDao.findAll());
        employee.setSalary(450_000);
        System.out.println(employeeDao.findAll());
        employeeDao.update(employee);
        System.out.println(employeeDao.findAll());
        employeeDao.deleteById(employee.getId());
        System.out.println(employeeDao.findAll());
        */
        Employee employee2 =
                new Employee(null, "Cserepes Virág",
                        "HR advisor", 420_000,
                        LocalDateTime.of(2026, 1, 1,
                                8, 0, 0));
        Company company = new Company(null, "ACME Kft.");
        company.getEmployees().add(employee2);
        employee2.setCompany(company);
        company = companyDao.create(company);
        //System.out.println(companyDao.findAll());
        //System.out.println(employeeDao.findAll());

        List<Company> companies = companyDao.findAllWithEmployees();
        System.out.println("Listing employees of all companies");
        companies.forEach(c -> System.out.println(c.getEmployees()));
    }
}
