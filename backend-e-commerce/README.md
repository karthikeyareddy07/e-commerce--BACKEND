# Retail E-Commerce Backend

A custom E-Commerce REST API Backend built with Spring Boot 4, JPA, Hibernate, and MySQL.

## Overview

This project provides a RESTful API for managing e-commerce products with features including:
- CRUD operations for products
- Product search and filtering
- Pagination support
- Price range filtering
- Category filtering

## Technology Stack

- **Framework**: Spring Boot 4
- **Database**: MySQL
- **ORM**: JPA / Hibernate
- **Build Tool**: Maven
- **Language**: Java 21

## API Endpoints

### Product Management

| Endpoint | Method | Description |
|----------|--------|-------------|
| `/api/products` | GET | Retrieve all products |
| `/api/products/paged` | GET | Retrieve products with pagination |
| `/api/products/{id}` | GET | Retrieve a product by ID |
| `/api/products` | POST | Create a new product |
| `/api/products/{id}` | PUT | Update a product by ID |
| `/api/products/{id}` | PATCH | Partially update a product |
| `/api/products/{id}` | DELETE | Delete a product |

### Product Search

| Endpoint | Method | Parameters | Description |
|----------|--------|------------|-------------|
| `/api/products/search/partial` | GET | `title` | Search products by partial title match |
| `/api/products/search/exact` | GET | `title` | Search products by exact title match |
| `/api/products/search/price` | GET | `price` | Search products by exact price |
| `/api/products/search/title-and-price` | GET | `title`, `price` | Search products by title and price |
| `/api/products/category/{category}` | GET | `category` | Filter products by category |
| `/api/products/filter/price-range` | GET | `min`, `max` | Filter products by price range |

## Configuration

### Application Properties

The application is configured via `src/main/resources/application.properties`:

- `spring.application.name`: retail-backend
- `server.port`: 8081 (default, configurable via `SERVER_PORT` env var)
- Database connection via `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` environment variables
- External Fake Store API base URL via `FAKESTORE_API_URL` env var
- Seed data enabled via `FAKESTORE_SEED_ENABLED` env var

### Database Setup

Ensure MySQL is running and configure the connection properties:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/retail_db?createDatabaseIfNotExist=true&useSSL=false
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## Building and Running

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run

# Or run the Maven wrapper
./mvnw spring-boot:run
```

## License

This project is licensed under the MIT License.