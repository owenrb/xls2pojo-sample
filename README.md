# xls2pojo-sample

This project demonstrates how to use the [xls2pojo](https://github.com/owenrb/xls2pojo) library in a Spring Boot application with Apache Camel.

## Overview

The application uses an Apache Camel route to monitor a directory for an Excel file. When the file is found, it is processed using the `xls2pojo` library to convert the rows of the Excel sheet into a list of Java objects (POJOs). These objects are then persisted to an in-memory H2 database.

## How to Run

### Prerequisites

*   Java 17 or later
*   Apache Maven

### Running the Application

You can run the application using the Maven wrapper provided:

```bash
./mvnw spring-boot:run
```

The application will start, and the Camel route will be activated. It will process the `sample/sample-01.xlsx` file.

## What it Does

1.  **File Polling**: The Camel route, defined in `src/main/java/com/example/demo/route/ParticipantRoute.java`, polls the `sample/` directory for the `sample-01.xlsx` file.
2.  **Excel to POJO Conversion**: The `xls2pojo` library is used to convert the data in the Excel file into a `java.util.List` of `com.example.demo.model.Participant` objects.
3.  **Database Persistence**: Each `Participant` object from the list is then saved to an in-memory H2 database using Spring Data JPA.

You can see the log output in the console, showing each participant being processed and saved.

## Key Technologies

*   [Spring Boot](https://spring.io/projects/spring-boot)
*   [Apache Camel](https://camel.apache.org/)
*   [xls2pojo](https://github.com/owenrb/xls2pojo)
*   [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
*   [H2 Database](https://www.h2database.com)
*   [Lombok](https://projectlombok.org/)