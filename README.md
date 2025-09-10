# HR Application - Spring Boot Backend

This is the backend API for the HR Application built with Spring Boot, JPA, and Oracle Database.

## Features

- **List Employees**: Retrieve all employee information
- **Search by Employee ID**: Find specific employee by ID
- **Search by Name**: Find employees by first name or last name
- **Update Employee Record**: Update employee details
- **Delete Employee Record**: Remove employee from database
- **Import XML Data**: Import employee data from XML files

## Technology Stack

- Java 21
- Spring Boot 3.4.9
- Spring Data JPA
- Oracle Database
- Jackson XML
- Lombok
- Maven

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- Oracle Database Server
- Oracle JDBC Driver (ojdbc11)

## Database Setup

1. Create an Oracle database instance
2. Create a user with appropriate permissions:
   ```sql
   CREATE USER hr IDENTIFIED BY hr;
   GRANT CONNECT, RESOURCE TO hr;
   GRANT CREATE TABLE TO hr;
   ```

3. Update the database connection properties in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:oracle:thin:@localhost:1521:xe
   spring.datasource.username=hr
   spring.datasource.password=hr
   ```

## Running the Application

1. Clone the repository
2. Navigate to the project directory:
   ```bash
   cd hr-app-java
   ```

3. Build the project:
   ```bash
   mvn clean install
   ```

4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

The application will start on `http://localhost:8080`

## API Endpoints

### Employee Management

- `GET /api/employees` - List all employees
- `GET /api/employees/{id}` - Get employee by ID
- `GET /api/employees/search?name={name}` - Search employees by name
- `POST /api/employees` - Create new employee
- `PUT /api/employees/{id}` - Update employee
- `DELETE /api/employees/{id}` - Delete employee

### Additional Search Endpoints

- `GET /api/employees/division/{division}` - Get employees by division
- `GET /api/employees/building/{building}` - Get employees by building
- `GET /api/employees/title/{title}` - Get employees by title

### XML Import

- `POST /api/import/xml` - Import employees from XML file upload
- `POST /api/import/xml/string` - Import employees from XML string content

## Sample XML Format

```xml
<?xml version="1.0" encoding="UTF-8"?>
<employees>
    <employee id="129">
        <firstname>Jane</firstname>
        <lastname>Doe</lastname>
        <title>Engineer</title>
        <division>Materials</division>
        <building>327</building>
        <room>19</room>
    </employee>
</employees>
```

## Database Schema

The application will automatically create the `EMPLOYEES` table with the following structure:

```sql
CREATE TABLE EMPLOYEES (
    EMPLOYEE_ID NUMBER PRIMARY KEY,
    FIRST_NAME VARCHAR2(255) NOT NULL,
    LAST_NAME VARCHAR2(255) NOT NULL,
    TITLE VARCHAR2(255) NOT NULL,
    DIVISION VARCHAR2(255) NOT NULL,
    BUILDING VARCHAR2(255) NOT NULL,
    ROOM VARCHAR2(255) NOT NULL
);
```

## Testing the API

You can test the API using tools like Postman or curl. Here are some example requests:

### List all employees
```bash
curl -X GET http://localhost:8080/api/employees
```

### Create a new employee
```bash
curl -X POST http://localhost:8080/api/employees \
  -H "Content-Type: application/json" \
  -d '{
    "id": 100,
    "firstName": "John",
    "lastName": "Smith",
    "title": "Developer",
    "division": "IT",
    "building": "100",
    "room": "A1"
  }'
```

### Import XML data
```bash
curl -X POST http://localhost:8080/api/import/xml \
  -F "file=@sample-employees.xml"
```

## Configuration

The application uses the following configuration files:

- `application.properties` - Database and application configuration
- `pom.xml` - Maven dependencies

## Logging

The application includes comprehensive logging at DEBUG level for development. Adjust logging levels in `application.properties` for production use.

## CORS

CORS is enabled for all origins to allow frontend integration. Configure specific origins for production use.
