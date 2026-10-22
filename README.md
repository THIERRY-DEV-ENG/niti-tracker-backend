# Niti Tracker Backend

Backend for Niti Tracker, an attendance management system for organisations that run scheduled sessions. Built with Spring Boot, Spring Data JPA and PostgreSQL.

### Student details

- **Name:** Nishimwe Thierry
- **Student ID:** 27884
- **Project:** Niti Tracker
- **Course:** INSY 8322 Web Technology and Internet, AUCA (mid-term project)
- **Lecturer:** Patrick Dushimimana

### Requirements

- JDK 17 or newer
- PostgreSQL 18
- Postman
- An editor or IDE for Java (this project was built in Antigravity IDE, VS Code also works)

### How to run

1. Create the database: `CREATE DATABASE niti_tracker_db;`
2. Set the database password as an environment variable (PowerShell): `$env:DB_PASSWORD="your-postgres-password"`
3. Start the application from the project folder: `.\mvnw spring-boot:run`

The API runs on `http://localhost:8080`. Tables are created automatically on first start.