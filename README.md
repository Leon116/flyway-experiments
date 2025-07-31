# Flyway Experiments

This repository contains some experiments using Flyway Java-base migrations and Spring Dependency Injection.

## Branch: test-no-jpa-bean

On this branch the example application uses a Java-based Flyway migration, which makes use of Springs dependency
injection mechanism.
A non JPA bean is injected into the migration.
The Flyway migrations work just fine.

## Branch: test-jpa-bean

On this branch the example application uses a Java-based Flyway migration, which makes use of Springs dependency
injection mechanism.
A JPA repository is injected into the migration.
An exception is risen on startup, because a circular bean dependency is detected.