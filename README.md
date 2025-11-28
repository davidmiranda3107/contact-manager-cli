# Contact Manager CLI (Java)

A simple Command-Line Contact Management System built in Java.  
Provides full CRUD operations, searching, filtering by tags and sorting — implemented using Java Streams and persisted to a local JSON file.

## Features

- Add, update, delete and view contacts (CRUD)
- Search contacts by name, email or phone (case-insensitive)
- Filter contacts by tag (e.g., `work`, `friend`)
- Sort contacts by name or creation date
- Persistence to `contacts.json` (using Gson) with LocalDateTime support
- Unit tests with JUnit 5 for core `ContactManager` logic

## Project Structure

```md
src/main/java/com/david/contactmanager/
├── Main.java
├── Contact.java
├── ContactManager.java
└── FileHandler.java

src/test/java/com/david/contactmanager/
├── ContactManagerTest.java
```

## Dependencies

Add these to your `pom.xml`:

```xml
<!-- Gson for JSON serialization -->
<dependency>
  <groupId>com.google.code.gson</groupId>
  <artifactId>gson</artifactId>
  <version>2.10.1</version>
</dependency>

<!-- JUnit 5 for tests -->
<dependency>
  <groupId>org.junit.jupiter</groupId>
  <artifactId>junit-jupiter</artifactId>
  <version>5.10.0</version>
  <scope>test</scope>
</dependency>
```

## How to run

Build the project:

```
mvn clean install
```

Run the application from Maven:

```
mvn exec:java -Dexec.mainClass="com.david.contactmanager.Main"
```

Or run Main.java directly from your IDE.

## How to run tests

```
mvn test
```

This will run the JUnit tests located in src/test/java/.

## Notes & Improvements
- FileHandler persists contacts to contacts.json; you can extend it to support multiple storage formats (CSV, DB).
- Add validation for email and phone formats (regex) to improve data quality.
- Add interactive paging for long contact lists.
- Consider dependency injection for easier testing and mocking of FileHandler.


## Purpose
This project is part of a personal portfolio to strengthen programming fundamentals in Java and develop real, practical applications.
