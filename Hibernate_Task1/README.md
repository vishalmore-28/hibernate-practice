# Hibernate_Task1 — Hibernate ORM 7 Configuration & `SessionFactory` Lifecycle

Demonstrates bootstrapping Hibernate 7 `Configuration` and `SessionFactory`, opening a `Session`, executing a native health-check query, and closing resources cleanly with `try-with-resources`.

## Package Structure
- `com.NIT.Hibernate_Task1` — `App` entry point verifying `SessionFactory` & database probe
- `com.NIT.Hibernate_Task1.util` — `HibernateUtil` managing configuration loading & fallback
- `src/main/resources/com/NIT/Hibernate_Task1/hibernate.cfg.xml` — Oracle XE configuration
- `src/main/resources/com/NIT/Hibernate_Task1/hibernate-h2.cfg.xml` — Portable H2 in-memory configuration for CI/tests
- `src/test/java/com/NIT/Hibernate_Task1/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Moved Hibernate XML config to `src/main/resources`**: Renamed `hibernate-cnf.xml` to `hibernate.cfg.xml` and removed whitespace inside XML `<property>` values.
2. **Fixed unclosed `SessionFactory` resource leak**: Wrapped `SessionFactory` and `Session` in `try-with-resources` and added `HibernateUtil` with clean Oracle-to-H2 fallback for portable execution.
3. **Upgraded to Java 17 & JUnit 5**: Added JUnit 5 tests verifying `SessionFactory` open/close lifecycle, native `SELECT 1` probe, and invalid config path guards.

## Build, Test & Run
```bash
mvn test
```
