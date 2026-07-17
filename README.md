# Development Exercise

Small Spring Boot REST API that serves employee data from `src/main/resources/employees.json`.

## Run

```bash
./mvnw spring-boot:run
```

The API runs at `http://localhost:8080`.

## Build

```bash
./mvnw clean package
```

## Test

```bash
./mvnw test
```

## Endpoints

### Get all employees

```http
GET /api/employees
```

Returns all employees from the local JSON file.

### Filter employees by department

```http
GET /api/employees?department=Engineering
```

The department filter is case-insensitive. If no employee matches, the response is an empty list.

### Get employee by ID

```http
GET /api/employees/{id}
```

Returns one employee when the ID exists.

## Employee model

```json
{
  "id": 1,
  "firstName": "Aiko",
  "lastName": "Kim",
  "email": "aiko.kim@company.com",
  "department": "Product",
  "jobTitle": "Product Analyst",
  "salary": 100796,
  "hireDate": "2019-11-05",
  "employmentType": "Part-Time",
  "isActive": true
}
```

## Errors

Errors use the same JSON shape:

```json
{
  "message": "Employee not found"
}
```

Cases handled:

- `404 Not Found` when an employee ID does not exist.
- `400 Bad Request` when the ID path value is not a valid number.

## Project structure

```text
src/main/java/dev/chinnaphat/app
  controllers/   REST endpoints
  services/      Employee lookup and filtering logic
  models/        Employee data model
  exceptions/    API exception handling

src/main/resources
  employees.json Employee data loaded at startup

src/test/java/dev/chinnaphat/app
  controllers/   Controller tests
  services/      Service tests
```
