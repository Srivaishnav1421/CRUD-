package com.example.demo.repository; // Matches your folder exactly

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.model.Employee;

/**
 * The @Repository annotation tells Spring this is a database bean.
 * JpaRepository<Employee, Long> means:
 * - Employee: This is the table we are working with.
 * - Long: This is the data type of the ID (Primary Key).
 */
@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // You don't need to write save(), findAll(), or delete() methods.
    // Spring Boot provides them automatically!
}