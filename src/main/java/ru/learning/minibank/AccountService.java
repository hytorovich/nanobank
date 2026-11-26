package ru.learning.minibank;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class AccountService {
    private final Map<Long, Account> accounts = new HashMap<>();
    private long nextId = 1;

    public synchronized Account create() {
        Account account = new Account(nextId++, BigDecimal.ZERO);
        accounts.put(account.id(), account);
        return account;
    }

    public synchronized Account get(long id) {
        Account account = accounts.get(id);
        if (account == null) {
            throw new NoSuchElementException("Счёт не найден");
        }
        return account;
    }

    public synchronized Account deposit(long id, BigDecimal amount) {
        requirePositive(amount);
        Account account = get(id);
        Account updated = new Account(id, account.balance().add(amount));
        accounts.put(id, updated);
        return updated;
    }

    public synchronized Account withdraw(long id, BigDecimal amount) {
        requirePositive(amount);
        Account account = get(id);
        if (account.balance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Недостаточно средств");
        }
        Account updated = new Account(id, account.balance().subtract(amount));
        accounts.put(id, updated);
        return updated;
    }

    private void requirePositive(BigDecimal amount) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Сумма должна быть положительной");
        }
    }

    public record Account(long id, BigDecimal balance) {}
}
