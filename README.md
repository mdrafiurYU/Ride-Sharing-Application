# Ride Sharing Microservices Application

A scalable ride-sharing web application built with microservices architecture using Java, Spring Boot, and multiple databases.

## Architecture

- **API Gateway**: Routes requests to appropriate microservices
- **User Service**: Manages users and drivers (PostgreSQL)
- **Ride Service**: Handles ride operations (MongoDB)
- **Location Service**: Manages driver locations and proximity searches (Neo4j)

## Technologies

- Java 17
- Spring Boot 3.1.0
- Spring Cloud Gateway
- PostgreSQL
- MongoDB
- Neo4j
- Docker & Docker Compose
- Maven

## Quick Start

1. **Clone and Build**:
   ```bash
   chmod +x scripts/build.sh
   ./scripts/build.sh
