package com.akshay.employee.service;
import com.akshay.employee.entity.Employee;
import com.akshay.employee.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService{
	private final EmployeeRepository repository;
	
	public EmployeeService(EmployeeRepository repository) {
		this.repository = repository;
	}
	
	public Employee addEmployee(Employee employee) {
		return repository.save(employee);
	}
	
	public List<Employee> getAllEmployees(){
		return repository.findAll();
	}
	
	public Employee getEmployeeById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
	}
	
	public List<Employee> getByDepartment(String department){
		return repository.findByDepartment(department);
	}
	
	public Employee updateEmployee(Long id, Employee employee) {
		Employee existing = getEmployeeById(id);
		
		existing.setname(employee.getName());
		existing.setEmail(employee.getEmail());
		existing.setDepartment(employee.getDepartment());
		existing.setSalary(employee.getSalary());
		
		return repository.save(existing);
		}
	public void deleteEmployee(Long id) {
		repository.deleteById(id);
	}
	
}