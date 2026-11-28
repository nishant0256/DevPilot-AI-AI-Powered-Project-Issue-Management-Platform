# 🚀 DevPilot AI

### AI-Powered Project Management & Issue Tracking Platform

**Build Smarter. Manage Better. Develop Faster.**

DevPilot AI is a modern project management platform designed to simplify software development workflows. It provides centralized project management, issue tracking, and task organization through a scalable backend architecture.

The platform aims to evolve into an intelligent development assistant with AI-powered automation, AI agents, and Retrieval-Augmented Generation (RAG).

---

## ✨ Key Features

- **Project Management:** Create, view, update, and delete projects.
- **Issue Management:** Manage development issues with dedicated CRUD operations.
- **Pagination & Sorting:** Efficiently retrieve and organize project records.
- **Advanced Filtering:** Filter projects using project names and statuses.
- **Input Validation:** Validate incoming API requests to maintain data integrity.
- **Global Exception Handling:** Centralized error handling with structured JSON responses.
- **Duplicate Prevention:** Prevent duplicate project names.
- **Database Integration:** Persistent data management using PostgreSQL and Spring Data JPA.
- **Health Monitoring:** Backend and database health-check endpoints.

---

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Backend Programming |
| Spring Boot 4.1.2 | Backend Framework |
| Spring Data JPA | Database Operations |
| Hibernate | ORM |
| PostgreSQL 18.6 | Database |
| Maven | Dependency Management |
| React | Frontend |
| REST APIs | Backend Communication |
| IntelliJ IDEA | Development IDE |
| Git & GitHub | Version Control |

---

## 🏗️ Project Architecture

```text
DevPilot-AI/
│
├── backend/
│   ├── src/main/java/
│   │   └── com/devpilot/backend/
│   │       ├── project/
│   │       ├── issue/
│   │       ├── service/
│   │       ├── repository/
│   │       ├── exception/
│   │       └── config/
│   │
│   └── src/main/resources/
│       └── application.properties
│
├── frontend/
│   └── React Application
│
└── README.md
```

*Note: Directory names represent the logical project organization; adjust them to match your actual repository.*

---

## ⚙️ Backend API Endpoints

### Project Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/projects` | Create project |
| GET | `/api/projects` | Get all projects |
| GET | `/api/projects/{id}` | Get project by ID |
| PUT | `/api/projects/{id}` | Update project |
| DELETE | `/api/projects/{id}` | Delete project |
| GET | `/api/projects/page` | Paginated project retrieval |

### Issue Management

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/issues` | Create issue |
| GET | `/api/issues` | Get all issues |
| GET | `/api/issues/{id}` | Get issue by ID |
| GET | `/api/issues/project/{projectId}` | Get issues by project |
| PUT | `/api/issues/{id}` | Update issue |
| DELETE | `/api/issues/{id}` | Delete issue |

### Health Monitoring

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/health` | Application health |
| GET | `/api/health/database` | Database health |

---

## 💻 Installation & Setup

### Prerequisites

Install the following before running the application:

- Java JDK 25
- PostgreSQL 18.6
- Maven
- Node.js and npm
- IntelliJ IDEA
- Git

### 1. Clone Repository

```bash
git clone https://github.com/YOUR_USERNAME/DevPilot-AI.git

cd DevPilot-AI
```

### 2. Configure PostgreSQL

Create a database:

```sql
CREATE DATABASE devpilot_db;
```

Configure your database connection in `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/devpilot_db
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8080
```

Set your database credentials in your environment before starting the application.

### 3. Run Spring Boot Backend

Navigate to the backend directory:

```bash
cd backend
```

Build the application:

```bash
mvn clean install
```

Run the application:

```bash
mvn spring-boot:run
```

Backend URL:

```text
http://localhost:8080
```

### 4. Run React Frontend

Navigate to the frontend directory:

```bash
cd frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

---

## 🧪 API Testing

You can test backend APIs using:

- Postman
- Swagger UI (if configured)
- Browser for GET endpoints

---

## 🔮 Future Enhancements

The following features are planned for future development:

- AI-powered project management assistant.
- AI agents for automated development workflows.
- RAG-based documentation and knowledge retrieval.
- LLM integration for intelligent issue analysis.
- Automated issue categorization and prioritization.
- GitHub integration for repository and commit tracking.
- Real-time notifications and collaboration.
- Microservices-based architecture.

---

## 🎯 Project Objective

The primary objective of DevPilot AI is to build an intelligent development ecosystem that reduces manual project management work and improves developer productivity through automation and AI-powered assistance.

This project is being developed with a focus on scalable architecture, clean code practices, REST API development, and modern full-stack technologies.

---

## 👨‍💻 Developer

**Developed by:** Nishant Kumar

**Project:** DevPilot AI

**GitHub:** [Your GitHub Profile](https://github.com/)

---

⭐ If you find this project interesting, consider giving it a star!

**DevPilot AI — Your Intelligent Development Companion.**
