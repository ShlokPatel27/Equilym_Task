# OPD Management System

A small OPD (Outpatient Department) mini-module built for the Java Developer Intern assignment. It uses **Spring Boot, Spring Data JPA, MySQL and Angular** and covers the three required workflows: patient registration, appointment booking and doctor consultation summary.

> This repository contains the project source code. It is intended to be cloned, reviewed and run by a developer. It is not a hosted public website. No deployment is required just to submit the GitHub repository.

## Features

### 1. Patient Registration
- Register a patient with name, gender, age and phone number.
- View the registered patient list.
- Search patients by name or phone number.

### 2. Appointment Booking
- Book an appointment for a registered patient.
- Enter doctor name, appointment date and time.
- View appointments scheduled for the current day.

### 3. Consultation Summary
- Select a pending appointment.
- Record two vitals: blood pressure and temperature.
- Add short consultation notes.
- Save the consultation and mark the appointment as completed.
- View completed consultation history for a selected patient.

## Technology Stack

| Layer | Technology |
|---|---|
| Frontend | Angular 18, TypeScript, HTML, CSS |
| Backend | Java 17+, Spring Boot 3.4.5, Spring Web |
| Persistence | Spring Data JPA, Hibernate |
| Database | MySQL 8+ |
| Build tools | Maven, npm |

## Repository Structure

```text
OPD-Management-System/
├── backend/
│   ├── src/main/java/com/opd/
│   │   ├── config/       # CORS configuration
│   │   ├── controller/   # REST API controllers
│   │   ├── model/        # JPA entities
│   │   └── repository/   # Spring Data repositories
│   ├── src/main/resources/application.properties
│   ├── .env.example
│   └── pom.xml
├── frontend/
│   ├── src/app/          # Angular screen and API service
│   ├── src/environments/ # Frontend API URL configuration
│   ├── package.json
│   └── angular.json
├── .gitignore
└── README.md
```

## Requirements to run locally

- JDK 17 or newer (JDK includes `java` and `javac`)
- Maven 3.6.3 or newer
- MySQL Server 8 or newer
- Node.js 20 or newer and npm

## Setup and Run

### 1. Create the database

Start MySQL and run this query in MySQL Workbench or the MySQL command line:

```sql
CREATE DATABASE opd_db;
```

### 2. Configure and start the backend

Open `backend/src/main/resources/application.properties`. The default configuration expects a local MySQL server and the `root` user. Set your own MySQL password as the `DB_PASSWORD` environment variable, or update the local property value for your machine. Do not commit real passwords to GitHub.

From a terminal opened in the `backend` folder, run:

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`. JPA creates/updates the required tables automatically (`ddl-auto=update`).

### 3. Install and start the Angular frontend

Open another terminal in the `frontend` folder and run:

```bash
npm install
npm start
```

Open `http://localhost:4200` in your browser. The frontend API base URL is configured in `frontend/src/environments/environment.ts`.

## REST API Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/patients` | List patients |
| GET | `/api/patients?search=term` | Search by name or phone |
| POST | `/api/patients` | Register a patient |
| POST | `/api/appointments` | Book an appointment |
| GET | `/api/appointments/today` | List today's appointments |
| GET | `/api/appointments/patient/{patientId}` | List appointments for a patient |
| POST | `/api/consultations` | Save consultation and complete appointment |
| GET | `/api/consultations/patient/{patientId}` | View completed consultation history |

## Push this project to GitHub

1. Extract this ZIP file.
2. Open the extracted `OPD-Management-System` folder in VS Code.
3. Open the terminal in that folder.
4. Create an empty GitHub repository (do not initialize it with a README, license or `.gitignore`, since this project already contains a README and `.gitignore`).
5. Run the following commands, replacing the URL with your own GitHub repository URL:

```bash
git init
git add .
git commit -m "Initial commit: OPD Management System"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

After pushing, refresh the GitHub repository page. Make sure the `backend`, `frontend`, `.gitignore` and `README.md` are visible.

## Notes and Scope

- The assignment's optional login and reports are intentionally not included; the required three workflows are the focus.
- No real patient information should be used in a demo repository. Use fictional sample data only.
- This is a small academic/demo module, not a production-ready clinical records system. Authentication, authorization, audit logging, privacy controls and production database hardening would be required before real clinical use.
