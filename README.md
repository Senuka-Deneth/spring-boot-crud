# Lab-05 Maven Session — Part 02 Spring Boot CRUD Application

**Student:** Senuka Deneth  
**Registration number:** 245525T

## Purpose

Spring Boot + Maven REST API that performs full CRUD on a **Student** entity, using a layered package structure (controller, service, repository, model, config) and an in-memory H2 database.

## API

| Method | Endpoint | Description | Status codes |
|--------|----------|-------------|--------------|
| POST | `/api/students` | Create a student | 201 Created |
| GET | `/api/students` | List all students | 200 OK |
| GET | `/api/students/{id}` | Get one student | 200 OK / 404 |
| PUT | `/api/students/{id}` | Update a student | 200 OK / 404 |
| DELETE | `/api/students/{id}` | Delete a student | 204 No Content / 404 |

## Build and run

Requirements: Java 21+ and Apache Maven 3.9+.

```bash
mvn clean
mvn compile
mvn test
mvn package
mvn install
mvn spring-boot:run
```

Or run the packaged JAR:

```bash
java -jar target/spring-boot-crud-0.0.1-SNAPSHOT.jar
```

### Example requests

```bash
curl -s http://localhost:8080/api/students
curl -s -X POST http://localhost:8080/api/students \
  -H "Content-Type: application/json" \
  -d '{"name":"Ada Lovelace","email":"ada@example.com","course":"Computer Science"}'
curl -s http://localhost:8080/api/students/1
curl -s -X PUT http://localhost:8080/api/students/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"Ada Lovelace","email":"ada@example.com","course":"Mathematics"}'
curl -s -o /dev/null -w "%{http_code}\n" -X DELETE http://localhost:8080/api/students/1
```
