# Healthcare Management System (Assignment 4)

Spring Boot REST API project for a simple healthcare management system.

## Tech Stack
- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA (Hibernate)
- PostgreSQL

## Database
Database name: `healthcare_db`

Tables:
- hospital
- patient
- medical_professional

## Configuration
`src/main/resources/application.properties`

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/healthcare_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
