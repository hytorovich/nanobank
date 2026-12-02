package ru.learning.nanobank.repositories;

import ru.learning.nanobank.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository
        extends JpaRepository<Employee, Integer>{
}
