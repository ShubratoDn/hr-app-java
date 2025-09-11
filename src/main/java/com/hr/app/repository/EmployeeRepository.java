package com.hr.app.repository;

import com.hr.app.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    /**
     * Find employee by ID
     */
    Optional<Employee> findById(Long id);
    
    /**
     * Find employees by first name (case insensitive)
     */
    List<Employee> findByFirstNameIgnoreCaseContaining(String firstName);
    
    /**
     * Find employees by last name (case insensitive)
     */
    List<Employee> findByLastNameIgnoreCaseContaining(String lastName);
    
    /**
     * Find employees by first name or last name (case insensitive)
     */
    @Query("SELECT e FROM Employee e WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(e.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> findByNameContainingIgnoreCase(@Param("name") String name);
    
    /**
     * Find employees by division
     */
    List<Employee> findByDivisionIgnoreCase(String division);
    
    /**
     * Find employees by division (contains, case insensitive)
     */
    List<Employee> findByDivisionIgnoreCaseContaining(String division);
    
    /**
     * Find employees by building
     */
    List<Employee> findByBuilding(String building);
    
    /**
     * Find employees by building (contains, case insensitive)
     */
    List<Employee> findByBuildingIgnoreCaseContaining(String building);
    
    /**
     * Find employees by title
     */
    List<Employee> findByTitleIgnoreCaseContaining(String title);

    /**
     * Find employees by room (contains, case insensitive)
     */
    List<Employee> findByRoomIgnoreCaseContaining(String room);

    /**
     * Search across first name, last name, title, division, building, and room
     */
    @Query("""
        SELECT e FROM Employee e
        WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(e.lastName)  LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(e.title)     LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(e.division)  LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(e.building)  LIKE LOWER(CONCAT('%', :q, '%'))
           OR LOWER(e.room)      LIKE LOWER(CONCAT('%', :q, '%'))
    """)
    List<Employee> searchAllFields(@Param("q") String q);

    /**
     * Find a likely duplicate by natural key (case-insensitive match)
     */
    Optional<Employee> findFirstByFirstNameIgnoreCaseAndLastNameIgnoreCaseAndDivisionIgnoreCaseAndBuildingIgnoreCaseAndRoomIgnoreCase(
            String firstName,
            String lastName,
            String division,
            String building,
            String room
    );
}
