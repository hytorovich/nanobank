CREATE TABLE employees (
                           id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                           name VARCHAR(15),
                           surname VARCHAR(25),
                           department VARCHAR(20),
                           salary INTEGER
);