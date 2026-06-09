package com.jbk.Employee.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jbk.Employee.entity.Employee;
import com.jbk.Employee.repository.EmployeeRepository;

@Service
public class EmployeeService {

	private final EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository) {
		this.repository = repository;
	}

	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}

	public List<Employee> getAllEmployees() {
		return repository.findAll();
	}

	public Employee getEmployeeById(Long id) {
		return repository.findById(id).orElse(null);
	}

	// Update Employee
	public Employee updateEmployee(Long id, Employee employee) {

		Employee existingEmployee = repository.findById(id).orElse(null);

		if (existingEmployee != null) {
			existingEmployee.setName(employee.getName());
			existingEmployee.setEmail(employee.getEmail());
			existingEmployee.setDepartment(employee.getDepartment());
			existingEmployee.setSalary(employee.getSalary());

			return repository.save(existingEmployee);
		}

		return null;
	}

	public String deleteEmployee(Long id) {
		repository.deleteById(id);
		return "Employee deleted successfully";
	}

}
