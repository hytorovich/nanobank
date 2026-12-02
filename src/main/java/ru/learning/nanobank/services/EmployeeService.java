package ru.learning.nanobank.services;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.learning.nanobank.entities.Employee;
import ru.learning.nanobank.repositories.EmployeeRepository;

@Service
@Transactional(readOnly = true)
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }


    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee get(Integer id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new NoSuchElementException("Сотрудник не найден"));
    }

    @Transactional
    public Employee create(String name, String surname,
                           String department, Integer salary) {

        Employee employee =
                new Employee(name, surname, department, salary);

        return repository.save(employee);
    }

    @Transactional
    public Employee update(Integer id, String name,
                           String surname, String department,
                           Integer salary) {

        Employee employee = get(id);
        employee.update(name, surname, department, salary);

        return employee;
    }

    @Transactional
    public void delete(Integer id) {
        Employee employee = get(id);
        repository.delete(employee);
    }

}