# Employee Management System

This is a Spring Boot application for managing employees, departments, addresses, and projects. It demonstrates the use of Spring Data JPA, Flyway for database migrations, and RESTful APIs.

## Technologies Used

- **Java 21**
- **Spring Boot 3.5.6**
- **Spring Data JPA**
- **PostgreSQL** (Production/Development)
- **H2 Database** (Testing)
- **Flyway** (Database Migrations)
- **Lombok**
- **Maven**

## Prerequisites

- Java 21 or higher
- Maven 3.x
- PostgreSQL instance

## Configuration

The application requires several environment variables to connect to the PostgreSQL database. These are defined in `src/main/resources/application.yml`.

| Variable | Description |
| --- | --- |
| `DB_HOST` | Hostname of the PostgreSQL server |
| `DB_PORT` | Port of the PostgreSQL server (usually 5432) |
| `DB_NAME` | Name of the database |
| `DB_USERNAME` | Database user |
| `DB_PASSWORD` | Database password |

## Getting Started

1. **Clone the repository**
2. **Configure Environment Variables**: Set the required database variables in your environment or IDE.
3. **Build the project**:
   ```bash
   ./mvnw clean package
   ```
4. **Run the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

## Database Migrations

Database migrations are managed by Flyway. Migration scripts are located in `src/main/resources/db/migration`. When the application starts, Flyway will automatically apply any pending migrations.

## API Endpoints

### Employees (`/api/employees`)
- `GET /api/employees`: Get all employees (sorted). Supports `sortBy` and `direction` query parameters.
- `GET /api/employees/paginate`: Get paginated list of employees. Supports `page`, `size`, `sortBy`, and `direction` parameters.
- `GET /api/employees/onboard`: Trigger a sample onboarding process for a new employee.

### Addresses (`/api/addresses`)
- `GET /api/addresses`: Get all addresses.
- `GET /api/addresses/{id}`: Get address by ID.
- `POST /api/addresses`: Create a new address.
- `PUT /api/addresses/{id}`: Update an existing address.
- `DELETE /api/addresses/{id}`: Delete an address.

## Testing

The project uses H2 as an in-memory database for testing. To run tests:
```bash
./mvnw test
```
The test configuration is located in `src/test/resources/application-test.yml`.
