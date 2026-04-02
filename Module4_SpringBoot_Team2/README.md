# Fidzulu SpringBoot API Projects Repository

Welcome to the Fidzulu SpringBoot API Projects repository.

This repository contains multiple independent Spring Boot API projects that serve as enterprise-style starter foundations for the Module 4 project work. Teams will use this repository to build the required backend APIs for the FidZulu experience by applying the Spring Boot, layering, validation, MyBatis, logging, and error-handling patterns demonstrated during training.

---

## Project API Scope

For this phase of the project, teams are expected to implement backend support for the following features:

- Shipping address management
- Account retrieval
- Product retrieval
- Region retrieval
- Category retrieval

### Provided API Contracts

MVP OpenAPI specifications are provided for:

- Addresses
- Accounts
- Products
- Categories

These provided specs define the primary frontend-dependent API contracts and should be treated as the priority implementation scope for this phase. That provided-spec scope should be completed before Module 6 begins.

The OpenAPI spec files are located in:

- `open-api-specs/accounts-addresses-api.json`
- `open-api-specs/products-api.json`

### Team-Defined API Contract

Region retrieval is also required, but its API contract is not provided. Teams are expected to define that contract themselves based on their analysis of the current database design and the OOAD representations developed during the project.

### Implementation Responsibility

Across all required APIs, teams are responsible for implementing the backend solution themselves using the Module 4 patterns for:

- Controller → Service → Repository layering
- Validation of incoming request data
- Repository-backed data access
- Mapping into domain models or DTOs where appropriate
- Consistent error handling and logging

Teams are also expected to continue applying the engineering principles and best practices established in earlier sprints, including clean code, branch discipline, testing, traceability, and professional Git/GitHub workflow habits.

### Building on Previous Sprints

As you work through this project repository, continue applying the relevant engineering principles, best practices, and reproducible professional workflows introduced in the earlier sprints:

- **Advanced SQL and Database Foundations**
- **Implementing Business Rules and Node.js Service Layer**
- **Designing Data-Driven Applications with Java**

This phase of the program continues the progression built into each sprint. You are expected to build on the skills, patterns, workflows, and ideas developed in earlier sprints, while also applying the new design and implementation ideas introduced in the current module. This is intended to strengthen your ability to analyze requirements, make sound, defensible engineering design decisions, and deliver professional-quality solutions with increasing confidence and independence.

---

## Repository Structure

Each API project folder contains the following key files and directories:

- `src/main/java` -- Java source code for the API
- `src/main/resources` -- Configuration and resource files
- `src/test` -- Unit and integration tests
- `src/test/resources` -- Test configuration and resource files
- `Dockerfile` -- Container build instructions
- `pom.xml` -- Maven build descriptor

This structure follows standard Spring Boot conventions and supports containerized deployment.

---

## Configuration Setup (Required for Local Execution)

For security and enterprise best practices, real credential files are **not committed** to this repository.

Instead, you will see configuration template files such as:

- `src/main/resources/application-dev.properties.example`
- `src/test/resources/application.properties.example`

### How to Configure for Local Development

1. **Copy the example file**

   Example:

   `application-dev.properties.example` → `application-dev.properties`

2. **Rename the file**

   Remove the `.example` extension so Spring Boot can detect it.

3. **Add your local credentials**

   Replace all `CHANGE_ME` placeholders with appropriate local values, such as:

   - Database URL
   - Username
   - Password

4. **Do NOT commit real credential files**

   The repository `.gitignore` is configured to help prevent accidental commits of sensitive files. Never push files containing real credentials to GitHub.

---

## Running the Application

Once configuration files are properly renamed and updated:

```bash
mvn clean spring-boot:run
```

Or build the JAR:

```bash
mvn clean package
java -jar target/<artifact-name>.jar
```

---

## Design Philosophy

These projects are intentionally:

- Minimal
- Layered (Controller → Service → Repository)
- Profile-aware (dev/test/prod)
- Container-ready
- Free of committed secrets

They are designed to serve as clean starter foundations for enterprise API development.

---

## Extending the Repository

To add new API projects:

- Duplicate an existing API project folder or generate a new Spring Boot project
- Update the folder name and the `artifactId` in the `pom.xml` to match the new folder name
- Rename packages if needed for clarity
- Update the main application class name and package declarations if package names are changed
- Add or update the project README as needed

---

## Important Reminder

If a credential file is accidentally committed:

1. Remove it immediately
2. Update `.gitignore` if necessary
3. Rotate the exposed credentials

Protecting secrets is a non-negotiable enterprise requirement.
