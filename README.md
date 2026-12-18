# customer-ms

A Gradle-based Java/Spring Boot microservice (`customer-ms`) built for customer operations and backend integration.

## Tech Stack

* **Language:** Java 25
* **Framework:** Spring Boot 4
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
* **PowerShell** (Windows) or a Unix-compatible shell

Verify your Java installation:

```powershell
java -version
```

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

## Running Tests

```powershell
.\gradlew.bat test
```

## Git Workflow

To check status and push changes from PowerShell:

```powershell
git status
git add .
git commit -m "Add README.md"
git push
```

## Troubleshooting

* **Permission denied on macOS/Linux:** Run `chmod +x gradlew` before executing `./gradlew`.
* **Port already in use:** Update `server.port` in `src/main/resources/application.properties` or `application.yaml`.
* **IDE sync issues:** Reload the Gradle project in IntelliJ IDEA (`Ctrl + Shift + O` in the Gradle tool window) or run `.\gradlew.bat clean build --refresh-dependencies`.
