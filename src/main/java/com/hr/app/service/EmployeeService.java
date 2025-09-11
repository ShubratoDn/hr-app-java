package com.hr.app.service;

import com.hr.app.entity.Employee;
import com.hr.app.repository.EmployeeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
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
     * Flexible search by optional field; if field is null/blank, search across all fields
     */
    @Transactional(readOnly = true)
    public List<Employee> searchEmployees(String query, List<String> fields) {
        log.info("Searching employees. fields={}, query={}", fields, query);

        if(fields == null || fields.isEmpty() || !fields.contains("all")){
            if (query == null || query.isBlank()) return List.of();
        }


        // If no fields provided → search across all columns
        if (fields == null || fields.isEmpty()) return employeeRepository.searchAllFields(query);

        // Normalize and flatten comma-separated values
        var selected = fields.stream()
                .filter(f -> f != null && !f.isBlank())
                .flatMap(f -> java.util.Arrays.stream(f.split(",")))
                .map(String::trim)
                .map(String::toLowerCase)
                .filter(s -> !s.isBlank())
                .collect(java.util.stream.Collectors.toCollection(java.util.LinkedHashSet::new));

        if (selected.isEmpty()) return employeeRepository.searchAllFields(query);

        // Map fields to repository finders, merge distinct by id (preserve order)
        var byId = new java.util.LinkedHashMap<Long, Employee>();

        for (String f : selected) {
            List<Employee> batch;
            switch (f) {
                case "id":
                    Long id = null;
                    try{
                        Employee employee = employeeRepository.findById(Long.parseLong(query)).get();
                        batch = List.of(employee); break;
                    }catch (Exception e){
                        batch = new ArrayList<>(); break;
                    }
                case "all":
                    batch = employeeRepository.findAll(); break;
                case "firstname": case "first_name": case "first-name":
                    batch = employeeRepository.findByFirstNameIgnoreCaseContaining(query); break;
                case "lastname": case "last_name": case "last-name":
                    batch = employeeRepository.findByLastNameIgnoreCaseContaining(query); break;
                case "title":
                    batch = employeeRepository.findByTitleIgnoreCaseContaining(query); break;
                case "division":
                    batch = employeeRepository.findByDivisionIgnoreCaseContaining(query); break;
                case "building":
                    batch = employeeRepository.findByBuildingIgnoreCaseContaining(query); break;
                case "room":
                    batch = employeeRepository.findByRoomIgnoreCaseContaining(query); break;
                default:
                    batch = employeeRepository.searchAllFields(query); break;
            }
            for (Employee e : batch) if (e.getId() != null) byId.putIfAbsent(e.getId(), e);
        }

        return new java.util.ArrayList<>(byId.values());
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

    /**
     * Find likely duplicate by natural key
     */
    @Transactional(readOnly = true)
    public Optional<Employee> findByNaturalKey(String firstName, String lastName, String division, String building, String room) {
        if (firstName == null || lastName == null || division == null || building == null || room == null) {
            return Optional.empty();
        }
        return employeeRepository
                .findFirstByFirstNameIgnoreCaseAndLastNameIgnoreCaseAndDivisionIgnoreCaseAndBuildingIgnoreCaseAndRoomIgnoreCase(
                        firstName, lastName, division, building, room
                );
    }
}
