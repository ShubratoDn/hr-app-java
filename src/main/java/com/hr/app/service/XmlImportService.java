package com.hr.app.service;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import com.hr.app.dto.EmployeeXmlDto;
import com.hr.app.dto.EmployeesXmlDto;
import com.hr.app.entity.Employee;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class XmlImportService {

    private static final Logger log = LoggerFactory.getLogger(XmlImportService.class);

    private final EmployeeService employeeService;
    private final XmlMapper xmlMapper;
    
    @Autowired
    public XmlImportService(EmployeeService employeeService, XmlMapper xmlMapper) {
        this.employeeService = employeeService;
        this.xmlMapper = xmlMapper;
    }
    
    /**
     * Import employees from XML file
     */
    public List<Employee> importEmployeesFromXml(MultipartFile file) throws IOException {
        log.info("Starting XML import from file: {}", file.getOriginalFilename());
        
        try {
            // Parse XML content
            String xmlContent = new String(file.getBytes());
            EmployeesXmlDto employeesXmlDto = xmlMapper.readValue(xmlContent, EmployeesXmlDto.class);
            
            List<Employee> importedEmployees = new ArrayList<>();
            
            if (employeesXmlDto.getEmployees() != null) {
                for (EmployeeXmlDto xmlEmployee : employeesXmlDto.getEmployees()) {
                    Employee employee = convertXmlDtoToEntity(xmlEmployee);


                    if(employeeService.findByNaturalKey(xmlEmployee.getFirstName(), xmlEmployee.getLastName(), xmlEmployee.getDivision(), xmlEmployee.getBuilding(), xmlEmployee.getRoom()).isPresent()){
                        log.warn("Employee with ID {} already exists, skipping import", employee.getId());
                        continue;
                    }else {
                        employee.setId(null);
                    }

                    Employee savedEmployee = employeeService.createEmployee(employee);
                    importedEmployees.add(savedEmployee);
                    log.info("Imported employee: {} {} (ID: {})", 
                            savedEmployee.getFirstName(), savedEmployee.getLastName(), savedEmployee.getId());
                }
            }
            
            log.info("XML import completed. {} employees imported successfully", importedEmployees.size());
            return importedEmployees;
            
        } catch (Exception e) {
            log.error("Error importing XML file: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to import XML file: " + e.getMessage(), e);
        }
    }
    
    /**
     * Import employees from XML string content
     */
    public List<Employee> importEmployeesFromXmlString(String xmlContent) throws IOException {
        log.info("Starting XML import from string content");
        
        try {
            // Parse XML content
            EmployeesXmlDto employeesXmlDto = xmlMapper.readValue(xmlContent, EmployeesXmlDto.class);
            
            List<Employee> importedEmployees = new ArrayList<>();
            
            if (employeesXmlDto.getEmployees() != null) {
                for (EmployeeXmlDto xmlEmployee : employeesXmlDto.getEmployees()) {
                    Employee employee = convertXmlDtoToEntity(xmlEmployee);

                    // Check if employee already exists (guard null)
                    if (employee.getId() != null && employeeService.employeeExists(employee.getId())) {
                        log.warn("Employee with ID {} already exists, skipping import", employee.getId());
                        continue;
                    }

                    // If XML supplies an ID that does NOT exist → force insert via generated sequence
                    if (employee.getId() != null && !employeeService.employeeExists(employee.getId())) {
                        employee.setId(null);
                    }

                    Employee savedEmployee = employeeService.createEmployee(employee);
                    importedEmployees.add(savedEmployee);
                    log.info("Imported employee: {} {} (ID: {})", 
                            savedEmployee.getFirstName(), savedEmployee.getLastName(), savedEmployee.getId());
                }
            }
            
            log.info("XML import completed. {} employees imported successfully", importedEmployees.size());
            return importedEmployees;
            
        } catch (Exception e) {
            log.error("Error importing XML content: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to import XML content: " + e.getMessage(), e);
        }
    }
    
    /**
     * Convert XML DTO to Employee entity
     */
    private Employee convertXmlDtoToEntity(EmployeeXmlDto xmlDto) {
        Employee employee = new Employee();
        employee.setId(xmlDto.getId());
        employee.setFirstName(xmlDto.getFirstName());
        employee.setLastName(xmlDto.getLastName());
        employee.setTitle(xmlDto.getTitle());
        employee.setDivision(xmlDto.getDivision());
        employee.setBuilding(xmlDto.getBuilding());
        employee.setRoom(xmlDto.getRoom());
        return employee;
    }
}
