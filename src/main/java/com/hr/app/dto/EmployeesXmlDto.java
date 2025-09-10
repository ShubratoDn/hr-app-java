package com.hr.app.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlElementWrapper;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;
import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import java.util.List;

@JacksonXmlRootElement(localName = "employees")
public class EmployeesXmlDto {
    
    @JacksonXmlElementWrapper(useWrapping = false)
    @JacksonXmlProperty(localName = "employee")
    private List<EmployeeXmlDto> employees;
    
    // Default constructor
    public EmployeesXmlDto() {
    }
    
    // Constructor with employees list
    public EmployeesXmlDto(List<EmployeeXmlDto> employees) {
        this.employees = employees;
    }
    
    // Getters and Setters
    public List<EmployeeXmlDto> getEmployees() {
        return employees;
    }
    
    public void setEmployees(List<EmployeeXmlDto> employees) {
        this.employees = employees;
    }
}
