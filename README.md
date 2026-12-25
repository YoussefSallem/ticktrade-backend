# TickTrade Backend

A containerized RESTful backend service for managing products and inventory, built with **Java 21**, **Spring Boot 3.5**, **Spring Data JPA**, **PostgreSQL**, **Flyway**, and **Docker**.

## Key Features & Architecture
* **Layered MVC Architecture:** Clean separation between Controllers, Services, Repositories, JPA Entities, and Request/Response DTOs (`NewProductRequest`, `UpdateProductRequest`, `ProductResponse`).
* **Database Migrations:** Automated schema versioning and migrations managed by **Flyway**.
* **Validation & Auditing:** Input validation using Jakarta Bean Validation and automatic entity timestamp auditing (`@EnableJpaAuditing`).
* **Containerized Deployment:** Multi-stage `Dockerfile` and `docker-compose.yml` for one-command startup of both the API and PostgreSQL database.

## Tech Stack
* **Language:** Java 21
* **Framework:** Spring Boot 3.5 (Spring Web, Spring Data JPA, Validation)
* **Database & Migrations:** PostgreSQL, Flyway
* **DevOps & Build:** Docker, Docker Compose, Maven

---

## Getting Started

### Option 1: Run with Docker Compose (Recommended)
Run the entire stack (Spring Boot API + PostgreSQL) with a single command:

```bash
git clone https://github.com<your-username>/ticktrade-backend.git
cd ticktrade-backend
docker compose up --build -d
```
* **API Base URL:** `http://localhost:8090`
* **PostgreSQL Host Port:** `localhost:5333` (Database: `jfs`)

### Option 2: Run Locally with Maven
1. Ensure **Java 21** and **PostgreSQL** are installed and running locally.
2. Create a PostgreSQL database named `jfs`:
   ```sql
   CREATE DATABASE jfs;
   ```
3. Configure your database credentials via environment variables (`DB_URL`, `DB_USERNAME`, `DB_PASSWORD`) or `src/main/resources/application.properties`.
4. Start the application:
   ```bash
   ./mvnw spring-boot:run
   ```

---

## Project Structure
```text
src/main/java/com/ticktrade/ticktradebackend
├── controller/   # REST API endpoints
├── service/      # Business logic
├── repository/   # Spring Data JPA repositories
├── model/        # JPA entities
└── dto/          # Request/Response DTOs (NewProductRequest, UpdateProductRequest, ProductResponse)
src/main/resources
└── db/migration/ # Flyway SQL migration scripts
```
