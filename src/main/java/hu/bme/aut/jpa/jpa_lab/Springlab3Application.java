package hu.bme.aut.jpa.jpa_lab;

import hu.bme.aut.jpa.jpa_lab.dao.CompanyDao;
import hu.bme.aut.jpa.jpa_lab.dao.EmployeDao;
import hu.bme.aut.jpa.jpa_lab.model.Company;
import hu.bme.aut.jpa.jpa_lab.model.Employee;
import hu.bme.aut.jpa.jpa_lab.repository.EmployeeRepository;
import hu.bme.aut.jpa.jpa_lab.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;

@SpringBootApplication
public class Springlab3Application implements CommandLineRunner {
	@Autowired
	private EmployeeRepository employeeRepository;

	@Autowired
	private EmployeeService employeeService;

	@Override
	public void run(String... args) throws Exception {
		Stream.of(
				new Employee(null, "Bármi Áron",
						"Assistant sales representative", 380_000,
						LocalDateTime.of(2026, 1, 1,
								8, 0, 0)),
				new Employee(null, "Cserepes Virág",
						"HR advisor", 450_000,
						LocalDateTime.of(2025, 5, 1,
								8, 0, 0)),
				new Employee(null, "Nemoda Buda",
						"Senior product manager", 850_000,
						LocalDateTime.of(2021, 10, 15,
								8, 0, 0))
		).forEach(employeeRepository::save);
		System.out.println(employeeRepository.findAll());
		System.out.println("Number of all employees: " + employeeRepository.count());

		List<Employee> sortedEmployees = employeeRepository.findAll(Sort.by(Sort.Direction.DESC,"name"));
		System.out.println(sortedEmployees);

		Page<Employee> pagedEmployees = employeeRepository.findAll(PageRequest.of(0, 2,
				Sort.by("job")));
		System.out.println("Total elements: " + pagedEmployees.getTotalElements() + ", total pages:\n" + pagedEmployees.getTotalPages());
				pagedEmployees.forEach(System.out::println);
		System.out.println("Is first page: " +pagedEmployees.isFirst());
		System.out.println("Elements" + pagedEmployees.getContent());

		employeeRepository.findBySalaryGreaterThan(450_000, PageRequest.of(1,3,Sort.by("job")));
		System.out.println(employeeRepository.findByWorkStartBetween(LocalDateTime.of(2020,1,1,0,0,0),
				LocalDateTime.of(2022,1,1,0,0,0)));
		employeeService.printByNameAndJob("e","ADV");

		//employeeRepository.findAll().forEach(e -> employeeRepository.promoteJobTitle(e.getId()));
		try {
			employeeRepository.findAll().forEach(e -> employeeService.promoteBy(e.getId()));
		} catch (Exception _) {
		}


		System.out.println(employeeRepository.findAll());
	}

	static void main(String[] args) {
		SpringApplication.run(Springlab3Application.class, args);
	}
}
