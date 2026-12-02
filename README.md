# NanoBank — Employee Management REST API

Backend-приложение для управления сотрудниками банка с хранением данных в PostgreSQL.

## Стек технологий

- Java 21
- Spring Boot
- Spring MVC (REST API)
- Spring Data JPA / Hibernate ORM
- PostgreSQL
- Flyway
- Jakarta Bean Validation
- Spring AOP
- Gradle

## Возможности

| Метод | Endpoint | Описание |
|---|---|---|
| POST | `/employees` | Создание сотрудника |
| GET | `/employees` | Получение всех сотрудников |
| GET | `/employees/{id}` | Поиск по ID |
| PUT | `/employees/{id}` | Изменение сотрудника |
| DELETE | `/employees/{id}` | Удаление сотрудника |

Реализованы валидация входящих DTO, обработка ошибок HTTP 400/404, логирование сервисных методов через AOP и транзакционные операции с PostgreSQL.

## Архитектура

`Controller → Service → Spring Data JPA Repository → Hibernate → PostgreSQL`

- **Controller:** обработка HTTP-запросов.
- **Service:** логика приложения и транзакции.
- **Repository:** доступ к данным через Spring Data JPA.
- **Entity:** отображение Java-объектов на таблицы PostgreSQL.
- **Flyway:** создание и версионирование структуры базы данных.

## Локальный запуск

Требования: Java 21, PostgreSQL, Gradle Wrapper (включён в проект).

1. Создать пользователя PostgreSQL `wallet_user` и пустую базу `nanobank_dev`, назначив `wallet_user` владельцем базы.
2. Установить переменную окружения `DB_PASSWORD` с паролем этого пользователя.
3. Запустить приложение:

   ```bash
   ./gradlew bootRun
   ```

4. Flyway автоматически выполнит миграцию `V1__create_employees.sql` на пустой базе.
5. API станет доступным на `http://localhost:8080`.

## Пример HTTP-запроса

```http
POST http://localhost:8080/employees
Content-Type: application/json

{
  "name": "Ivan",
  "surname": "Petrov",
  "department": "IT",
  "salary": 50000
}
```

Остальные примеры находятся в `employees.http` (или `http/employees.http` — в зависимости от расположения файла).

## Дальнейшее развитие

- Автоматические модульные и интеграционные тесты
- Docker Compose
- CI/CD с GitHub Actions

Проект создан для практического изучения Spring Boot, ORM, PostgreSQL и архитектуры REST API.
