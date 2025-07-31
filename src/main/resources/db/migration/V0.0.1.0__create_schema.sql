CREATE TABLE greeting
(
    id       DECIMAL(3, 0) NOT NULL PRIMARY KEY,
    message  VARCHAR(128)  NOT NULL,
    language VARCHAR(32)   NOT NULL
);

INSERT INTO greeting (id, message, language)
VALUES (1, 'Hello World!', 'English'),
       (2, 'Hallo Welt!', 'Deutsch');