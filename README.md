# Niti Tracker Backend

This is the backend API for Niti Tracker. It is a digital system used by schools or organisations to manage their classes (sessions) and track who attends them. It is built using Spring Boot, Spring Data JPA, and PostgreSQL.

## Student Details

| | |
|---|---|
| **Name** | Nishimwe Thierry |
| **Student ID** | 27884 |
| **Project** | niti-tracker-backend |
| **Course** | INSY 8322 Web Technology and Internet (AUCA), Mid-Term Project |

## Technologies Used

- Java and Spring Boot (Spring Web, Spring Data JPA)
- PostgreSQL (the database)
- Maven (the build tool)
- Postman (to test the API)

## Entities

- **MemberGroup:** The group of students.
- **Organizer:** The teacher.
- **Course:** The subject being taught.
- **Venue:** The classroom.
- **Session:** The actual class event (with a date and status).
- **AttendanceEntry:** The roll call (who showed up).
- **SessionStatus (Enum):** PLANNED, OPEN, CLOSED, CALLED_OFF.

## How to Run the API

1. **Install what you need:** Make sure you have Java (JDK), PostgreSQL, and Git installed on your computer.

2. **Clone the project:**
   Open your terminal and run:
   
   git clone https://github.com/NishimweThierry/niti-tracker-backend.git
   cd niti-tracker-backend
   

3. **Create the database:**
   Open pgAdmin or your PostgreSQL terminal and create the database:
   
   CREATE DATABASE niti_tracker_db;
   

4. **Connect the database:**
   Open the file `src/main/resources/application.properties` and put your own database details:
   
   server.port=8080
   spring.datasource.url=jdbc:postgresql://localhost:5432/niti_tracker_db
   spring.datasource.username=<your-username>
   spring.datasource.password=<your-password>
   spring.jpa.hibernate.ddl-auto=update
   spring.jpa.show-sql=true
   

5. **Start the app:**
   - If you are on Windows, type: `mvnw.cmd spring-boot:run`
   - If you are on Mac or Linux, type: `./mvnw spring-boot:run`

6. **You are running!** 
   The app will start at http://localhost:8080. The tables will be created automatically by the system.

## Testing with Postman

1. Open Postman and click the **Import** button.
2. Choose the file named `niti-tracker-midterm.postman_collection.json` (it is in the main folder of this project).
3. **Very Important:** Before you test anything else, open the folder called **"Step 0 - Prepare Data"** and run those requests. This creates the base data (like rooms, teachers, and students) so the rest of the app works.
4. If you see `PASTE_..._ID` in the requests, replace them with the real IDs from your database.
5. Now you can open the other folders (Part A to Part F, and Bonus) and run the requests.

Every request is named with its exam ID (like A2, B1, C4, D2, etc.) so it is easy to find.

## Endpoints

| Part | ID | Endpoint |
|---|---|---|
| A | A2 | POST /api/{path}/save, GET /api/{path}/all, GET /api/{path}/{id}, PUT /api/{path}/update/{id}, DELETE /api/{path}/delete/{id} where {path} is courses, venues, organizers, member-groups or sessions |
| B | B1 | GET /api/member-groups/by-organization-name?organizationName= |
| B | B2 | GET /api/sessions/by-status?status= |
| B | B3 | GET /api/sessions/between?start=&end= |
| C | C1 | GET /api/organizers/by-course?name= |
| C | C2 | GET /api/venues/free |
| C | C3 | GET /api/courses/unused |
| C | C4 | GET /api/member-groups/of-organizer/{organizerId} |
| D | D1 | POST /api/sessions/save |
| D | D2 | PATCH /api/sessions/{id}/status?status= |
| D | D3 | PUT /api/organizers/{organizerId}/courses/{courseId} |
| D | D4 | PATCH /api/organizers/{organizerId}/venue?roomNumber= |
| E | E1 | POST /api/attendance-entries/save?sessionId= |
| E | E2 | GET /api/attendance-entries/member-group/{groupCode} |
| E | E3 | DELETE /api/attendance-entries/delete/{id} |
| F | F1 | GET /api/sessions/stats/by-status |
| F | F2 | PATCH /api/sessions/cancel-day?organizerId=&date= |
| Bonus | +5 | GET /api/dashboard/summary |
#### the end of my endpoints testing 