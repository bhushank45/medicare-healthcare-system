# Medicare Healthcare System — Phase 1: Complete Reference & Notes

**Module:** Phase 1 (Foundation — Labs 1, 2 & 3)  
**Stack:** Java 21, Spring Boot 3.x, Spring Data JPA (Hibernate), MySQL 8.x, Maven  

---

## 1. Architecture & Domain Overview (Lab 1)

### System Flow
```text
Client / Postman  <--[HTTP / JSON]-->  Controller (@RestController)
                                              |
                                              v
MySQL Database    <--[JPA / SQL]---->  Repository (JpaRepository)  <--  Service (@Service)
```

### Core Naming Conventions
| Category | Convention | Medicare Examples | Rules |
| :--- | :--- | :--- | :--- |
| **Java Classes & Entities** | `PascalCase` | `Doctor`, `DoctorService`, `HealthController` | Nouns, capitalized first letter |
| **Methods & Variables** | `camelCase` | `getAllDoctors()`, `consultationFee`, `experienceYears` | Verbs/nouns, lowercase first letter |
| **Database Tables & Columns** | `snake_case` | `doctors`, `experience_years`, `consultation_fee` | Plural table names, lowercase with underscores |
| **REST Endpoints (URIs)** | `kebab-case` | `GET /api/doctors`, `PUT /api/doctors/{id}` | Lowercase, plural nouns, stateless |
| **Git Branches** | `kebab-case` | `main`, `feat/doctor-crud`, `chore/config` | Descriptive lowercase prefix |

---

## 2. Maven Dependencies & Configuration (Lab 2)

### Essential `pom.xml` Starters
* **`spring-boot-starter-web`**: Includes Spring MVC, Jackson (JSON serialization/deserialization), and embedded Apache Tomcat (runs on port `8080`).
* **`spring-boot-starter-data-jpa`**: Includes Hibernate ORM, Spring Data repositories, and HikariCP connection pooling.
* **`mysql-connector-j`** (`<scope>runtime</scope>`): Official JDBC driver for connecting Java to MySQL 8.x.

### Secure `application.properties` Setup
Never hardcode database credentials in files committed to Git. Always externalize them using Spring placeholders:

```properties
spring.application.name=medicare-backend

# MySQL Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/medicare_db
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:}

# JPA / Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## 3. Core Annotations Cheatsheet (Labs 2 & 3)

### Spring Core & Stereotype Annotations
* **`@SpringBootApplication`**: Placed on `MedicareBackendApplication`. Combines `@Configuration`, `@EnableAutoConfiguration`, and `@ComponentScan`.
* **`@RestController`**: Placed on controller classes. Combines `@Controller` and `@ResponseBody` so methods return JSON/raw responses directly instead of HTML views.
* **`@Service`**: Marks the business logic class as a Spring-managed bean in the `ApplicationContext`.
* **`@Repository`**: Marks the data access interface as a Spring bean and enables automatic persistence exception translation.

### JPA / Hibernate Persistence Annotations
* **`@Entity`**: Mandatory annotation marking a Java class as a persistent database entity.
* **`@Table(name = "doctors")`**: Explicitly sets the MySQL table name (maps singular Java class `Doctor` to plural SQL table `doctors`).
* **`@Id`**: Marks the primary key field of the entity.
* **`@GeneratedValue(strategy = GenerationType.IDENTITY)`**: Delegates primary key generation to MySQL's `AUTO_INCREMENT`.
* **`@Column(name = "...", nullable = false)`**: Maps a Java field to a specific `snake_case` column name and enforces database-level constraints (e.g., `precision = 10, scale = 2` for currency).

### Spring Web / REST Request Annotations
| Annotation | HTTP Method | Typical Use Case | Example |
| :--- | :--- | :--- | :--- |
| **`@RequestMapping("/api/doctors")`** | Class-level | Defines the base URI prefix for all endpoints in a controller | `@RequestMapping("/api/doctors")` |
| **`@PostMapping`** | `POST` | Create a new resource (returns `201 Created`) | `@PostMapping` |
| **`@GetMapping`** | `GET` | Retrieve all resources or a single resource (`200 OK`) | `@GetMapping("/{id}")` |
| **`@PutMapping`** | `PUT` | Update an existing resource (`200 OK`) | `@PutMapping("/{id}")` |
| **`@DeleteMapping`** | `DELETE` | Remove a resource (`200 OK` or `204 No Content`) | `@DeleteMapping("/{id}")` |
| **`@RequestBody`** | Parameter | Deserializes incoming HTTP JSON payload into a Java object | `@RequestBody Doctor doctor` |
| **`@PathVariable`** | Parameter | Extracts dynamic values directly from the URI path | `@PathVariable Long id` |

---

## 4. Phase 1 Best Practices, Tips & Tricks

### 1. Constructor Injection over Field `@Autowired`
Always inject dependencies via a constructor with `private final` fields rather than putting `@Autowired` on fields:
```java
@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }
}
```
* **Why?** Enforces immutability (`final`), prevents circular dependencies at startup, and makes unit testing straightforward without needing a Spring container.

### 2. Always Use `BigDecimal` for Currency
* Never use `double` or `float` for `consultationFee` or payments—binary floating-point arithmetic causes rounding errors (e.g., `1200.00` becoming `1199.9999...`).
* Always pair `BigDecimal` in Java with `@Column(precision = 10, scale = 2)` in JPA, which maps cleanly to `DECIMAL(10,2)` in MySQL.

### 3. Let Hibernate Manage Local Table Creation (`ddl-auto=update`)
* Do **not** manually run `CREATE TABLE doctors (...)` in MySQL Workbench during local development.
* Create only the database (`CREATE DATABASE medicare_db;`) and let Hibernate auto-generate and update the tables from your `@Entity` classes.

### 4. Explicit HTTP Semantics with `ResponseEntity<T>`
* Wrap controller return types in `ResponseEntity<T>` instead of returning raw entities so you have full control over HTTP status codes:
  * `201 Created` when saving a new doctor (`POST`)
  * `200 OK` when fetching or updating records (`GET`, `PUT`)
  * `404 Not Found` when an ID does not exist in the database

---

## 5. Quick Troubleshooting Checklist

* **`Access denied for user` on startup:** Check that `DB_USERNAME` and `DB_PASSWORD` are set in your IntelliJ Run/Debug Configuration under **Modify options -> Environment variables**.
* **`Unknown database` error:** Verify the database name in `spring.datasource.url` matches the exact schema created in MySQL Workbench (`medicare_db` vs `medicaresys_db`).
* **`Connection refused` on port `3306`:** Confirm your local MySQL Server service is running before starting `MedicareBackendApplication`.
* **`404 Not Found` on endpoints:** Check that your controller class sits inside a sub-package of `com.medicare` (e.g., `com.medicare.controller`) so `@ComponentScan` detects it, and verify the `@RequestMapping` path.