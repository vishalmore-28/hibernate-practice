# Hibernate_Task2 — JPA Entity Mapping & `FoodOrder` CRUD Persistence

Demonstrates Hibernate 7 JPA entity mapping (`@Entity`, `@Table`, `@Id`, Lombok `@Data`) and transactional DAO operations (`save`, `findById`, `updateStatus`) with automatic rollback and `try-with-resources` session management.

## Package Structure
- `com.NIT.Hibernate_Task2` — `App` entry point exercising save, lookup, and status update
- `com.NIT.Hibernate_Task2.entity` — `FoodOrder` JPA entity
- `com.NIT.Hibernate_Task2.dao` — `FoodOrderDao` transactional data-access layer
- `com.NIT.Hibernate_Task2.util` — `HibernateUtil` configuration loader with portable H2 fallback
- `com.NIT.Hibernate_Task2.validation` — `BeanValidator` pre-persistence guards
- `src/main/resources/com/NIT/Hibernate_Task2/` — `hibernate.cfg.xml` (Oracle) & `hibernate-h2.cfg.xml` (H2)
- `src/test/java/com/NIT/Hibernate_Task2/AppTest.java` — JUnit 5 verification tests

## Bugs Fixed & Enhancements
1. **Fixed invalid Hibernate XML property names & classpath location**: Corrected `hibernate.connection.show_sql` -> `hibernate.show_sql` and `hbm2ddl.auto` -> `hibernate.hbm2ddl.auto`, updated `<mapping class>` to `com.NIT.Hibernate_Task2.entity.FoodOrder`, and moved config from `src/main/java` to `src/main/resources`.
2. **Added DAO layer, transaction rollback & resource safety**: Extracted persistence logic into `FoodOrderDao` with `try-with-resources` `Session` closing and automatic rollback on failure.
3. **Added pre-persistence validation & JUnit 5 tests**: Validated positive IDs, quantities, amounts, and non-blank fields via `BeanValidator` and verified real Hibernate 7 CRUD against H2 in JUnit 5.

## Build, Test & Run
```bash
mvn test
```
