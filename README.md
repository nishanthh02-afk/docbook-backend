# DocBook - Doctor Appointment System Backend

A complete doctor appointment booking REST API built with Spring Boot.

## 🚀 Tech Stack
- Java 21
- Spring Boot 4.0.6
- Spring Security + JWT Authentication
- MySQL Database
- Spring Data JPA + Hibernate
- JavaMailSender Email Notifications
- Swagger API Documentation

## ✨ Features
- JWT Authentication with 3 roles (PATIENT, DOCTOR, ADMIN)
- Doctor profile management
- Time slot creation and management
- Appointment booking with conflict prevention
- Appointment cancellation and status updates
- Email notifications for bookings
- Patient and doctor dashboards
- Admin panel for user and doctor management
- Global exception handling
- Input validation

## 🔑 API Endpoints

| Module | Endpoint | Access |
|--------|----------|--------|
| Auth | POST /api/auth/register | Public |
| Auth | POST /api/auth/login | Public |
| Doctors | GET /api/doctors | Public |
| Doctors | POST /api/doctors/profile | DOCTOR |
| TimeSlots | POST /api/slots | DOCTOR |
| TimeSlots | GET /api/slots/available | Public |
| Appointments | POST /api/appointments | PATIENT |
| Appointments | PUT /api/appointments/{id}/cancel | PATIENT |
| Reviews | POST /api/reviews | PATIENT |
| Admin | GET /api/admin/users | ADMIN |

## 📖 API Documentation
Run the project and visit:
http://localhost:8080/swagger-ui/index.html

## ⚙️ Setup and Installation

1. Clone the repository
git clone https://github.com/nishanthh02-afk/docbook-backend.git

2. Create MySQL database
CREATE DATABASE docbook_db;

3. Create application.properties and fill in your credentials

4. Run the application
./mvnw spring-boot:run

## 👨‍💻 Author
Nishanth — GitHub: https://github.com/nishanthh02-afk
