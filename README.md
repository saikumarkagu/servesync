# Serve Sync – Volunteer Management System

Serve Sync is a Spring Boot-based backend application designed to streamline volunteer coordination for NGOs, community organizations, and service initiatives. It provides RESTful APIs to manage volunteer data, enabling easy registration, updates, and retrieval of volunteer profiles.

---

## 🚀 Features

- Create, read, update, and delete volunteer records
- Input validation using Jakarta Bean Validation
- In-memory H2 database for development and testing
- RESTful API endpoints with clean layered architecture
- Ready for extension with event scheduling, filtering, and authentication

---

## 🛠 Tech Stack

- **Java 17+**
- **Spring Boot 3**
- **Maven**
- **Spring Web**
- **Spring Data JPA**
- **H2 Database**
- **Jakarta Validation**
- **Lombok** (optional)
- **Spring Boot DevTools** (optional)

---

## 📦 Project Structure

---

## ⚙️ Configuration

Edit `src/main/resources/application.properties`:

```properties
spring.application.name=serve-sync
spring.datasource.url=jdbc:h2:mem:servesyncdb;DB_CLOSE_DELAY=-1
spring.datasource.driverClassName=org.h2.Driver
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.h2.console.enabled=true
{
  "name": "Asha",
  "email": "asha@example.com",
  "phone": "9876543210",
  "skills": "medical, logistics"
}
