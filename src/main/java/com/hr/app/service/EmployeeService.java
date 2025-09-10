package com.hr.app.service;

import com.hr.app.entity.Employee;
import com.hr.app.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmployeeService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeService.class);

    private final EmployeeRepository employeeRepository;
    
    @Autowired
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
    
    /**
     * List all employees
     */
    @Transactional(readOnly = true)
    public List<Employee> listAllEmployees() {
        log.info("Retrieving all employees");
        return employeeRepository.findAll();
    }
    
    /**
     * Search employee by ID
     */
    @Transactional(readOnly = true)
    public Optional<Employee> searchByEmployeeId(Long employeeId) {
        log.info("Searching for employee with ID: {}", employeeId);
        return employeeRepository.findById(employeeId);
    }
    
    /**
     * Search employees by name (first name or last name)
     */
    @Transactional(readOnly = true)
    public List<Employee> searchEmployeesByName(String name) {
        log.info("Searching for employees with name containing: {}", name);
        return employeeRepository.findByNameContainingIgnoreCase(name);
    }
    
    /**
     * Create a new employee
     */
    public Employee createEmployee(Employee employee) {
        log.info("Creating new employee: {} {}", employee.getFirstName(), employee.getLastName());
        return employeeRepository.save(employee);
    }
    
    /**
     * Update employee record
     */
    public Employee updateEmployee(Long employeeId, Employee updatedEmployee) {
        log.info("Updating employee with ID: {}", employeeId);
        
        Optional<Employee> existingEmployeeOpt = employeeRepository.findById(employeeId);
        if (existingEmployeeOpt.isEmpty()) {
            throw new RuntimeException("Employee with ID " + employeeId + " not found");
        }
        
        Employee existingEmployee = existingEmployeeOpt.get();
        existingEmployee.setFirstName(updatedEmployee.getFirstName());
        existingEmployee.setLastName(updatedEmployee.getLastName());
        existingEmployee.setTitle(updatedEmployee.getTitle());
        existingEmployee.setDivision(updatedEmployee.getDivision());
        existingEmployee.setBuilding(updatedEmployee.getBuilding());
        existingEmployee.setRoom(updatedEmployee.getRoom());
        
        return employeeRepository.save(existingEmployee);
    }
    
    /**
     * Delete employee record
     */
    public void deleteEmployee(Long employeeId) {
        log.info("Deleting employee with ID: {}", employeeId);
        
        if (!employeeRepository.existsById(employeeId)) {
            throw new RuntimeException("Employee with ID " + employeeId + " not found");
        }
        
        employeeRepository.deleteById(employeeId);
    }
    
    /**
     * Check if employee exists by ID
     */
    @Transactional(readOnly = true)
    public boolean employeeExists(Long employeeId) {
        return employeeRepository.existsById(employeeId);
    }
    
    /**
     * Get employees by division
     */
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByDivision(String division) {
        log.info("Retrieving employees for division: {}", division);
        return employeeRepository.findByDivisionIgnoreCase(division);
    }
    
    /**
     * Get employees by building
     */
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByBuilding(String building) {
        log.info("Retrieving employees for building: {}", building);
        return employeeRepository.findByBuilding(building);
    }
    
    /**
     * Get employees by title
     */
    @Transactional(readOnly = true)
    public List<Employee> getEmployeesByTitle(String title) {
        log.info("Retrieving employees with title containing: {}", title);
        return employeeRepository.findByTitleIgnoreCaseContaining(title);
    }
}
