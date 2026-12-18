# customer-ms

A Gradle-based Java/Spring Boot microservice (`customer-ms`) built for customer operations and backend integration.

## Tech Stack

* **Language:** Java 25
* **Framework:** Spring Boot 4
* **Database:** MySQL (via Spring Data JPA / Hibernate)
* **Build Tool:** Gradle (with Gradle Wrapper)
* **IDE:** IntelliJ IDEA / VS Code

## Project Structure

```text
customer-ms/
├── .gradle/
├── .idea/
├── build/
├── gradle/
├── src/
├── .gitattributes
├── .gitignore
├── build.gradle
├── gradlew
├── gradlew.bat
├── HELP.md
├── README.md
└── settings.gradle
```

## Prerequisites

* **Java 25 JDK** installed and configured (`JAVA_HOME` set)
* **MySQL** installed and running locally
* **PowerShell** (Windows) or a Unix-compatible shell

Verify your Java installation:

```powershell
java -version
```

## Database Configuration

Before running the application, create the `customer` database in MySQL:

```sql
CREATE DATABASE customer;
```

Next, open `src/main/resources/application.yaml` (or `application.yml`) and update the datasource credentials with your local MySQL details:

```yaml
spring:
  application:
    name: customer-ms
  datasource:
    url: jdbc:mysql://localhost/customer
    username: root
    password: <Your-database-password>
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
server:
  port: 1010
```

* **`url`**: Keep `jdbc:mysql://localhost/customer` for a local MySQL instance, or replace `localhost` and `customer` if you use a different host, port (e.g., `localhost:3306`), or database name.
* **`username`**: Replace `root` if your MySQL server uses a different user.
* **`password`**: Replace `<Your-database-password>` with your actual MySQL password.
* **`ddl-auto: update`**: Automatically creates or updates tables based on your JPA entities on startup.
* **`show-sql: true`**: Logs generated SQL statements to the console.

> **Security Tip:** Avoid committing your real database password to version control. Use an environment variable (for example, `password: ${DB_PASSWORD}`) or revert the placeholder before pushing changes.

## Getting Started

### 1. Navigate to the Project Directory

```powershell
cd D:\Agentic_AI\customer-ms
```

### 2. Build the Project

**Windows (PowerShell):**

```powershell
.\gradlew.bat clean build
```

**macOS / Linux:**

```bash
./gradlew clean build
```

### 3. Run the Application

**Windows (PowerShell):**

```powershell
.\gradlew.bat bootRun
```

**macOS / Linux:**

```bash
./gradlew bootRun
```

Alternatively, run the packaged JAR after building:

```powershell
java -jar build\libs\customer-ms-0.0.1-SNAPSHOT.jar
```

The application starts on port **`1010`** (`http://localhost:1010`).

## Running Tests

```powershell
.\gradlew.bat test
```

## Troubleshooting

* **Database connection failed:** Confirm MySQL is running, the `customer` database exists, and the `url`, `username`, and `password` in `application.yaml` match your local setup.
* **Port `1010` already in use:** Change `server.port` in `src/main/resources/application.yaml` to an available port.
* **Permission denied on macOS/Linux:** Run `chmod +x gradlew` before executing `./gradlew`.
* **IDE sync issues:** Reload the Gradle project in IntelliJ IDEA (`Ctrl + Shift + O` in the Gradle tool window) or run `.\gradlew.bat clean build --refresh-dependencies`.
