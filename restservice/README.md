# RestService – Spring Boot REST Web Service

**Framework:** Spring Boot 3.3.5
**Language:** Java 21
**Build Tool:** Maven (with Maven Wrapper)
**Lab Sheet:** ICT3263 – RESTful Web Services

---

## 📁 Project Structure

```
RestService/
├── pom.xml                                        → Maven build config (Spring Boot parent)
├── mvnw / mvnw.cmd                                → Maven wrapper scripts
├── .mvn/wrapper/maven-wrapper.properties          → Maven wrapper settings
└── src/
    └── main/
        ├── java/com/example/restservice/
        │   ├── RestserviceApplication.java        → Spring Boot entry point
        │   └── RestService.java                   → REST controller (endpoints)
        └── resources/
            └── application.properties             → Server config (port 8080)
```

---

## 📄 File Explanations

### `pom.xml` — Maven Build Configuration
Defines the project dependencies and build settings.

- **Parent:** `spring-boot-starter-parent` — provides default dependency versions and Maven plugin configuration
- **`spring-boot-starter-web`** — pulls in Spring MVC, Jackson (JSON), and **embedded Tomcat** server; no external server needed
- **`spring-boot-maven-plugin`** — enables `mvn spring-boot:run` and packages the app as a runnable JAR
- **Java version:** 21

---

### `RestserviceApplication.java` — Application Entry Point
The main class that **boots the entire Spring application**.

- `@SpringBootApplication` — a shortcut annotation that enables:
  - `@Configuration` — allows defining Spring beans
  - `@EnableAutoConfiguration` — auto-configures Spring based on classpath (e.g., starts Tomcat because `spring-boot-starter-web` is present)
  - `@ComponentScan` — scans the package for `@RestController`, `@Service`, etc.
- `SpringApplication.run(...)` — starts the embedded **Tomcat** server on **port 8080**

```java
@SpringBootApplication
public class RestserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(RestserviceApplication.class, args);
    }
}
```

---

### `RestService.java` — REST Controller
Defines the **HTTP endpoints** that clients can call.

- `@RestController` — marks this class as a REST controller; return values are written directly to the HTTP response body (as plain text or JSON)
- `@RequestMapping("/service")` — all endpoints in this class are prefixed with `/service`

#### Endpoint 1 — `GET /service`
```java
@GetMapping
public String getText() {
    return "Welcome to RESTful Web Services!";
}
```
- No parameters required
- URL: `http://localhost:8080/service`
- Returns a static welcome message

#### Endpoint 2 — `GET /service/time?name=Mary`
```java
@GetMapping("/time")
public String getTime(@RequestParam("name") String name) {
    String serverTime = LocalDateTime.now()
        .format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
    return "Hello " + name + "! Server Time is: " + serverTime;
}
```
- `@RequestParam("name")` — reads the `?name=` query parameter from the URL
- `LocalDateTime.now()` — gets the current server timestamp
- Returns a personalised greeting with the live server time

---

### `application.properties` — Server Configuration
```properties
server.port=8080
spring.application.name=RestService
```
- Sets the embedded Tomcat port to **8080**
- Names the application `RestService` (shown in logs)

---

## ▶️ How to Run

### Step 1 – Start the Spring Boot server

Open a terminal in the `RestService/` folder (the folder containing `pom.xml`) and run:

```powershell
.\mvnw.cmd spring-boot:run
```

If the above doesn't work, use:
```powershell
.\mvnw spring-boot:run
```

Or if Maven is installed globally:
```bash
mvn spring-boot:run
```

> ⏳ **First run takes a few minutes** — Maven downloads Spring Boot and its dependencies.

Wait until you see this in the terminal:
```
Tomcat started on port 8080 (http) with context path '/'
Started RestserviceApplication in X.XXX seconds
```

---

### Step 2 – Test Endpoint 1 (browser or curl)

**Browser:**
```
http://localhost:8080/service
```

**Expected response:**
```
Welcome to RESTful Web Services!
```

---

### Step 3 – Test Endpoint 2 (browser or curl)

**Browser:**
```
http://localhost:8080/service/time?name=Mary
```

Replace `Mary` with your own name.

**Expected response:**
```
Hello Mary! Server Time is: 02-11-2026 10:30:15
```

---

### Step 4 – Stop the server
Press `Ctrl + C` in the terminal to stop the Spring Boot application.

---

## 🔑 Spring Boot / REST Key Concepts

| Annotation / Concept | Description |
|---|---|
| `@SpringBootApplication` | Enables auto-config, component scan, and bean registration |
| `@RestController` | Marks a class as a REST controller; responses go to HTTP body |
| `@RequestMapping("/service")` | Base URL prefix for all endpoints in the class |
| `@GetMapping` | Maps HTTP GET requests to a method |
| `@RequestParam("name")` | Reads a query parameter from the URL (`?name=value`) |
| `Embedded Tomcat` | Spring Boot includes a built-in web server — no external setup needed |
| `spring-boot:run` | Maven goal to compile and start the app in one command |

---

## 🔄 Request Flow

```
Browser / Client
     |
     |  GET http://localhost:8080/service/time?name=Mary
     ▼
Embedded Tomcat (port 8080)
     |
     |  Routes to @RequestMapping("/service") + @GetMapping("/time")
     ▼
RestService.getTime("Mary")
     |
     |  Builds: "Hello Mary! Server Time is: 21-11-2026 23:30:00"
     ▼
HTTP Response → Browser displays the string
```

---

## 🛠️ Troubleshooting

| Problem | Solution |
|---|---|
| `Port 8080 already in use` | Change `server.port=8081` in `application.properties` and update URLs |
| `mvnw.cmd` not recognized | Run `mvn spring-boot:run` instead (requires Maven installed globally) |
| White label error page | Make sure `RestService.java` is in the `com.example.restservice` package |
| App starts but no output | Check the terminal for errors; look for `Started RestserviceApplication` |
| First run is slow | Normal — Maven downloads ~50 MB of dependencies on the first run |

---

## 📌 Endpoints Summary

| Method | URL | Parameter | Response |
|---|---|---|---|
| GET | `/service` | None | `Welcome to RESTful Web Services!` |
| GET | `/service/time` | `?name=<YourName>` | `Hello <name>! Server Time is: dd-MM-yyyy HH:mm:ss` |
