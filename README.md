
# MiniBank API

Небольшой учебный REST API на Java и Spring Boot для работы с банковскими счетами.

Проект позволяет создавать счета, получать баланс, пополнять счет и снимать деньги.

В использовании:
- Java 21
- Spring Boot
- Spring MVC
- Spring AOP
- Bean Validation
- Gradle

Реализованы валидация входящих данных, обработка ошибок через @RestControllerAdvice и логирование времени выполнения методов через AOP.

HTTP-запросы:
- POST /accounts — создание счета
- GET /accounts/{id} — получение счета
- POST /accounts/{id}/deposit — пополнение
- POST /accounts/{id}/withdraw — снятие средств

Для тестирования запросов используется requests.http или Postman.

Данные хранятся в памяти приложения и сбрасываются после перезапуска.

Проект создан для практики Spring Boot, REST API, Dependency Injection, Validation и AOP.

