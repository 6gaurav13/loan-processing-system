# Loan Processing System

A Spring Boot application for processing loan applications across multiple providers with PostgreSQL persistence, Kafka notifications, and dual logging strategies.

## Features

- Submit loan applications
- Process applications through provider-specific processors
- Persist application state in PostgreSQL
- Publish Kafka notification events for processed applications
- Log car-loan activity to files
- Log home-loan activity to the database

## Tech Stack

- Java 21
- Spring Boot 3.x
- PostgreSQL
- Apache Kafka
- Docker Compose
- Maven

## Project Structure

- `src/main/java` — application code
- `src/main/resources` — configuration and SQL schema
- `docker-compose.yml` — PostgreSQL, Kafka, and app containers
- `Dockerfile` — app container image

## Prerequisites

Install the following:

- Docker Desktop
- Docker Compose
- Java 21 (optional if running locally)
- Maven 3.9+ (optional if running locally)

## Run with Docker

From the project root:

```bash
docker compose up --build
```

The application will be available at:

```bash
http://localhost:8080
```

## Useful commands

### View running containers

```bash
docker compose ps
```

### View application logs

```bash
docker compose logs -f loan-app
```

### Stop everything

```bash
docker compose down
```

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/loans/applications` | Submit a new loan application |
| POST | `/api/v1/loans/applications/{applicationId}/process` | Process a submitted application |
| GET | `/api/v1/loans/applications/{applicationId}` | Get application by ID |
| GET | `/api/v1/loans/applications` | List applications with optional filters |
| GET | `/api/v1/loans/providers?loanType=CAR_LOAN` | List providers for a loan type |
| GET | `/api/v1/loans/applications/{applicationId}/logs` | Get home-loan logs |

## Example API Calls

### 1) Get available providers

```bash
curl http://localhost:8080/api/v1/loans/providers?loanType=CAR_LOAN
```

### 2) Submit a car loan application

```bash
curl -X POST http://localhost:8080/api/v1/loans/applications \
  -H "Content-Type: application/json" \
  -d '{
    "loanType": "CAR_LOAN",
    "provider": "HDFC",
    "applicantName": "John Doe",
    "applicantEmail": "john@example.com",
    "loanAmount": 800000,
    "tenureMonths": 60
  }'
```

### 3) Process the application

```bash
curl -X POST http://localhost:8080/api/v1/loans/applications/<APPLICATION_ID>/process
```

### 4) Check the application status

```bash
echo "Application ID: <APPLICATION_ID>"
curl http://localhost:8080/api/v1/loans/applications/<APPLICATION_ID>
```

### 5) Check home-loan logs

```bash
curl http://localhost:8080/api/v1/loans/applications/<APPLICATION_ID>/logs
```

### 6) Check Kafka notifications

```bash
docker compose exec -T kafka /opt/kafka/bin/kafka-console-consumer.sh \
  --bootstrap-server localhost:9092 \
  --topic loan-notification-events
```

## Logging Behavior

- Car loans are logged to files under `/app/logs/car-loans/<APPLICATION_ID>.log`
- Home loans are logged into the `home_loan_logs` table in PostgreSQL

## GitHub Setup

1. Initialize git in the project:

```bash
git init
git add .
git commit -m "Initial commit"
```

2. Create a repository on GitHub.

3. Link it:

```bash
git branch -M main
git remote add origin https://github.com/<YOUR_USERNAME>/<YOUR_REPO_NAME>.git
git push -u origin main
```

## Notes

If you want to run it locally instead of with Docker, use:

```bash
mvn spring-boot:run
```
