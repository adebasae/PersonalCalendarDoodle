# PersonalCalendarDoodle

## Project Overview

This project is built with Java, Spring Boot, and Maven. It uses an in-memory H2 database for development and testing, exposes application metrics compatible with Prometheus, and provides Docker and Docker Compose configurations for easy deployment.

## Main Features

- In-memory H2 database
- Metrics with Prometheus
- Docker and Docker Compose
- Hexagonal architecture

## Technologies Used

- Java
- Spring Boot
- Maven
- SQL
- H2 Database (in-memory)
- Prometheus (metrics)
- Docker & Docker Compose

## Access

- **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- **H2 Console:** [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- **Prometheus Metrics:** [http://localhost:8080/actuator/prometheus](http://localhost:8080/actuator/prometheus)

## Deployment

To deploy the required infrastructure services using Docker Compose, run the following command:

```powershell
docker-compose up kafka zookeeper schema-registry -d
```

This will start Kafka, Zookeeper, and Schema Registry in detached mode.
