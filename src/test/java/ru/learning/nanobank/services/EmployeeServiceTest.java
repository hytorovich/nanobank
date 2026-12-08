package ru.learning.nanobank.services;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.learning.nanobank.entities.Employee;
import ru.learning.nanobank.repositories.EmployeeRepository;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class EmployeeServiceTest {

    private EmployeeRepository repository;
    private EmployeeService service;
    private Employee employee;

    @BeforeEach
    void setUp() {
        repository = mock(EmployeeRepository.class);
        service = new EmployeeService(repository);
        employee = new Employee("Ivan", "Petrov", "IT", 50_000);
        employee.setId(1);
    }

    @Test
    void FindEmployee() {
        when(repository.findById(1)).thenReturn(Optional.of(employee));

        Employee result = service.get(1);

        assertEquals("Ivan", result.getName());
        assertEquals(1, result.getId());
    }

    @Test
    void NotFindEmployee() {

        when(repository.findById(1)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> service.get(1));
    }

    @Test
    void shouldReturnAllEmployees() {
        when(repository.findAll()).thenReturn(List.of(employee));

        List<Employee> result = service.getAll();

        assertEquals(List.of(employee), result);
    }

    @Test
    void UpdateEmployeeWithoutChangingId() {
        when(repository.findById(1)).thenReturn(Optional.of(employee));

        Employee result = service.update(1, "Petr", "Sidorov", "HR", 60_000);

        assertEquals(1, result.getId());
        assertEquals("Petr", result.getName());
        assertEquals("Sidorov", result.getSurname());
        assertEquals("HR", result.getDepartment());
        assertEquals(60_000, result.getSalary());
    }

    @Test
    void NotDeleteWhenEmployeeIsMissing() {
        when(repository.findById(99)).thenReturn(Optional.empty());

        assertThrows(NoSuchElementException.class, () -> service.delete(99));
        verify(repository, never()).delete(any(Employee.class));
    }
}


