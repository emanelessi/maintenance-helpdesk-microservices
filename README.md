# Maintenance Helpdesk Management System

A microservices-based system for managing internal IT maintenance requests.

## Project Overview

The system helps organizations manage maintenance requests, assign technicians, and track request information through independent microservices.

## Architecture

The system includes:

- **API Gateway:** Provides a single entry point for client requests.
- **Discovery Server:** Uses Netflix Eureka for service registration and discovery.
- **Configuration Server:** Centralizes service configuration.
- **Technician Service:** Manages technician information.
- **Maintenance Request Service:** Manages maintenance requests and retrieves technician information through REST API.

Each business service has its own MySQL database.

## Technologies

- Java 17
- Spring Boot
- Spring Cloud
- Spring Cloud Gateway
- Netflix Eureka
- Spring Data JPA
- MySQL 8
- Docker and Docker Compose
- REST API

## Services and Ports

| Component | Port |
|---|---:|
| API Gateway | 8080 |
| Discovery Server | 8761 |
| Configuration Server | 8888 |
| Technician Service | 8081 |
| Maintenance Request Service | 8082 |

## Running the Project

1. Install Docker Desktop.
2. Clone this repository.
3. Create a `.env` file in the project root using `.env.example` as a template.
4. Set your database password in `.env`.
5. Run:

```bash
docker compose up --build