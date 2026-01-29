# Issue Tracker CLI

A Spring Boot application for managing issues in Google Sheets via a simple CRUD interface.

## Configuration

Create an `application.properties` file:

```properties
spring.application.name=issue-tracker-cli
google.sheets.spreadsheet-id=${SPREADSHEET_ID}
google.sheets.credentials-path=credentials.json
google.sheets.range=Sheets1
````

* `SPREADSHEET_ID` — the ID of your Google Sheet.
* `credentials.json` — Google API credentials file.
* `Sheets1` — the name of the sheet to use.

## Technology Stack

* Java 21
* Spring Boot 4
* Google Sheets API
* Lombok
* Picocli

## Build and Run with Docker

```dockerfile
# 1. Build
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# 2. Run
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
LABEL authors="SEM"
```

## Usage

The application implements the `StorageFacade` interface:

* `createIssue(Issue issue)` — create a new issue
* `updateIssue(Issue issue, Status status)` — update an existing issue
* `findById(String id)` — find an issue by ID
* `listIssuesByStatus(Status status)` — list issues by status
* `findAll()` — list all issues

Each `Issue` contains:

* `id` — unique identifier
* `description` — issue description
* `parentId` — parent issue ID (optional)
* `status` — issue status (`OPEN`, `IN_PROGRESS`, `CLOSED`)
* `createdAt` — creation timestamp
* `updatedAt` — last update timestamp
