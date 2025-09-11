package com.hr.app.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "EMPLOYEES")
public class Employee {
    
    public Employee() {
        // Default constructor
    }
    
    public Employee(Long id, String firstName, String lastName, String title, String division, String building, String room) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.title = title;
        this.division = division;
        this.building = building;
        this.room = room;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq_gen")
    @SequenceGenerator(name = "emp_seq_gen", sequenceName = "EMPLOYEES_SEQ", allocationSize = 1)
//    CREATE SEQUENCE EMPLOYEES_SEQ START WITH 1 INCREMENT BY 1;
    @Column(name = "EMPLOYEE_ID")
    private Long id;
    
    @NotBlank(message = "First name is required")
    @Column(name = "FIRST_NAME", nullable = false)
    private String firstName;
    
    @NotBlank(message = "Last name is required")
    @Column(name = "LAST_NAME", nullable = false)
    private String lastName;
    
    @NotBlank(message = "Title is required")
    @Column(name = "TITLE", nullable = false)
    private String title;
    
    @NotBlank(message = "Division is required")
    @Column(name = "DIVISION", nullable = false)
    private String division;
    
    @NotBlank(message = "Building is required")
    @Column(name = "BUILDING", nullable = false)
    private String building;
    
    @NotBlank(message = "Room is required")
    @Column(name = "ROOM", nullable = false)
    private String room;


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
}
