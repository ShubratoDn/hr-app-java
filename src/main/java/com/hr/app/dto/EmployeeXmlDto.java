package com.hr.app.dto;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlProperty;

public class EmployeeXmlDto {
    
    @JacksonXmlProperty(isAttribute = true)
    private Long id;
    
    @JacksonXmlProperty(localName = "firstname")
    private String firstName;
    
    @JacksonXmlProperty(localName = "lastname")
    private String lastName;
    
    @JacksonXmlProperty(localName = "title")
    private String title;
    
    @JacksonXmlProperty(localName = "division")
    private String division;
    
    @JacksonXmlProperty(localName = "building")
    private String building;
    
    @JacksonXmlProperty(localName = "room")
    private String room;
    
    // Default constructor
    public EmployeeXmlDto() {
    }
    
    // Constructor with all fields
    public EmployeeXmlDto(Long id, String firstName, String lastName, String title, String division, String building, String room) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        this.division = division;
        this.building = building;
        this.room = room;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getDivision() {
        return division;
    }
    
    public void setDivision(String division) {
        this.division = division;
    }
    
    public String getBuilding() {
        return building;
    }
    
    public void setBuilding(String building) {
        this.building = building;
    }
    
    public String getRoom() {
        return room;
    }
    
    public void setRoom(String room) {
        this.room = room;
    }

    @Override
    public String toString() {
        return "EmployeeXmlDto{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", title='" + title + '\'' +
                ", division='" + division + '\'' +
                ", building='" + building + '\'' +
                ", room='" + room + '\'' +
                '}';
    }
}
