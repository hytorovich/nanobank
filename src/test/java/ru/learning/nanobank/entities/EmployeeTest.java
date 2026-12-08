package ru.learning.nanobank.entities;

import org.junit.jupiter.api.Test;
import ru.learning.nanobank.entities.Employee;

import static org.junit.jupiter.api.Assertions.assertEquals;


class EmployeeTest {
    @Test
    public void createEmployee() {
        Employee employee =
                new Employee("Ivan", "Petrov", "IT", 50000);

        assertEquals("Ivan", employee.getName());
        assertEquals(50000, employee.getSalary());
    }

    @Test
    void updateEmployee() {
        Employee employee =
                new Employee("Ivan", "Petrov", "IT", 50000);

        employee.update("Petr", "Sidorov", "HR", 60000);

        assertEquals("Petr", employee.getName());
        assertEquals("HR", employee.getDepartment());
        assertEquals(60000, employee.getSalary());
    }
}