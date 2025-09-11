package com.hr.app.controller;

import com.hr.app.entity.Employee;
import com.hr.app.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(value = "/api/employees", produces = MediaType.APPLICATION_JSON_VALUE)
@CrossOrigin(origins = "*") // Allow CORS for Angular frontend
public class EmployeeController {
    
    private static final Logger log = LoggerFactory.getLogger(EmployeeController.class);
    private final EmployeeService employeeService;
    
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    
    /**
     * List all employees
     * GET /api/employees
     */
    @GetMapping
    public ResponseEntity<List<Employee>> listAllEmployees() {
        log.info("REST request to list all employees");
        List<Employee> employees = employeeService.listAllEmployees();
        return ResponseEntity.ok(employees);
    }
    
    /**
     * Search employee by ID
     * GET /api/employees/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Employee> searchByEmployeeId(@PathVariable Long id) {
        log.info("REST request to search employee by ID: {}", id);
        Optional<Employee> employee = employeeService.searchByEmployeeId(id);
        return employee.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * Search employees by name
     * GET /api/employees/search?name={name}
     */
    @GetMapping("/search")
    public ResponseEntity<List<Employee>> searchEmployees(
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "field", required = false) List<String> fields) {
        String query = name;
        log.info("REST request to search employees. fields={}, query={}", fields, query);
        List<Employee> employees = employeeService.searchEmployees(query, fields);
        return ResponseEntity.ok(employees);
    }
    
    /**
     * Create a new employee
     * POST /api/employees
     */
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee) {
        log.info("REST request to create employee: {} {}", employee.getFirstName(), employee.getLastName());
        // Ensure ID is not set so JPA sequence generates it
        employee.setId(null);
        Employee createdEmployee = employeeService.createEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }
    
    /**
     * Update employee record
     * PUT /api/employees/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id, @Valid @RequestBody Employee employee) {
        log.info("REST request to update employee with ID: {}", id);
        try {
            Employee updatedEmployee = employeeService.updateEmployee(id, employee);
            return ResponseEntity.ok(updatedEmployee);
        } catch (RuntimeException e) {
            log.error("Error updating employee: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Delete employee record
     * DELETE /api/employees/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Long id) {
        log.info("REST request to delete employee with ID: {}", id);
        try {
            employeeService.deleteEmployee(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            log.error("Error deleting employee: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
    
    /**
     * Get employees by division
     * GET /api/employees/division/{division}
     */
    @GetMapping("/division/{division}")
    public ResponseEntity<List<Employee>> getEmployeesByDivision(@PathVariable String division) {
        log.info("REST request to get employees by division: {}", division);
        List<Employee> employees = employeeService.getEmployeesByDivision(division);
        return ResponseEntity.ok(employees);
    }
    
    /**
     * Get employees by building
     * GET /api/employees/building/{building}
     */
    @GetMapping("/building/{building}")
    public ResponseEntity<List<Employee>> getEmployeesByBuilding(@PathVariable String building) {
        log.info("REST request to get employees by building: {}", building);
        List<Employee> employees = employeeService.getEmployeesByBuilding(building);
        return ResponseEntity.ok(employees);
    }
    
    /**
     * Get employees by title
     * GET /api/employees/title/{title}
     */
    @GetMapping("/title/{title}")
    public ResponseEntity<List<Employee>> getEmployeesByTitle(@PathVariable String title) {
        log.info("REST request to get employees by title: {}", title);
        List<Employee> employees = employeeService.getEmployeesByTitle(title);
        return ResponseEntity.ok(employees);
    }
}
