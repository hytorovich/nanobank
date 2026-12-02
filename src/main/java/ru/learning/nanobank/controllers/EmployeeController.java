package ru.learning.nanobank.controllers;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ru.learning.nanobank.entities.Employee;
import ru.learning.nanobank.services.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {
    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Employee get(@PathVariable Integer id) {
        return service.get(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee create(@Valid @RequestBody EmployeeRequest request) {
        return service.create(
                request.name(),
                request.surname(),
                request.department(),
                request.salary()
        );
    }

    @PutMapping("/{id}")
    public Employee update(
            @PathVariable Integer id,
            @Valid @RequestBody EmployeeRequest request) {

        return service.update(
                id,
                request.name(),
                request.surname(),
                request.department(),
                request.salary()
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    public record EmployeeRequest(

            @NotBlank(message = "Имя обязательно")
            @Size(max = 15)
            String name,

            @NotBlank(message = "Фамилия обязательна")
            @Size(max = 25)
            String surname,

            @NotBlank(message = "Отдел обязателен")
            @Size(max = 20)
            String department,

            @NotNull(message = "Зарплата обязательна")
            @Min(value = 0)
            Integer salary

    ) {}
}