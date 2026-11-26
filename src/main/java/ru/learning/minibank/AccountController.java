package ru.learning.minibank;

import jakarta.validation.Valid;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final AccountService service;

    public AccountController(AccountService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccountService.Account create() {
        return service.create();
    }

    @GetMapping("/{id}")
    public AccountService.Account get(@PathVariable long id) {
        return service.get(id);
    }

    @PostMapping("/{id}/deposit")
    public AccountService.Account deposit(@PathVariable long id,
                                          @Valid @RequestBody AmountRequest request) {
        return service.deposit(id, request.amount());
    }

    @PostMapping("/{id}/withdraw")
    public AccountService.Account withdraw(@PathVariable long id,
                                           @Valid @RequestBody AmountRequest request) {
        return service.withdraw(id, request.amount());
    }

    public record AmountRequest(
            @NotNull(message = "amount обязателен")
            @DecimalMin(value = "0.01", message = "amount должен быть не меньше 0.01")
            @Digits(integer = 15, fraction = 2, message = "amount: максимум 2 знака после запятой")
            BigDecimal amount) {}
}
