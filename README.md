## AI Resume Analyzer – Backend

This repository contains the backend service for the **AI Resume Analyzer**, a full-stack application that evaluates how well a resume matches a job description using AI.

The backend is responsible for handling resume processing, OCR-based text extraction, AI-driven analysis, and data persistence.

---

## 🚀 Features

* RESTful API for user and data management
* Resume upload support (PDF, DOCX, Image)
* OCR-based text extraction using Tesseract-OCR
* AI-powered resume-job analysis using Gemini AI
* Job fit scoring and personalized recommendations
* Scalable and maintainable layered architecture

---

## 🛠 Tech Stack

* Java 17
* Spring Boot
* Spring Data JPA (Hibernate)
* PostgreSQL
* Apache Tika
* Tesseract-OCR
* Gemini AI (Google Generative AI)

---

## 🧱 Architecture

```
Client Application
       ↓
REST API Layer (Spring Boot)
       ↓
Service Layer (Business Logic)
       ↓
Data Access Layer (JPA/Hibernate)
       ↓
PostgreSQL Database
       ↓
External Services
   ├─ Gemini AI (Analysis)
   └─ Tesseract OCR (Text Extraction)
```

---

## ⚙️ Prerequisites

Ensure the following are installed:

* Java JDK 17
* Maven
* PostgreSQL
* Tesseract-OCR

---

## 📦 Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/sszobaer/ai-resume-analyser-backend.git
cd Backend/ai-resume-analyzer-backend
```

---

### 2. Configure Database

Create a PostgreSQL database:

```
resume_analyzer_db
```

Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/resume_analyzer_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=9090

gemini.api.key=YOUR_GEMINI_API_KEY
gemini.api.url=https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent
```

---

### 3. Install Tesseract OCR

**Windows**

```bash
choco install tesseract
```

**macOS**

```bash
brew install tesseract
```

**Linux**

```bash
sudo apt-get install tesseract-ocr
```

---

### 4. Build and Run the Application

```bash
./mvnw clean install
./mvnw spring-boot:run
```

The backend server will start at:

```
http://localhost:9090
```

---

## 📡 API Endpoints

| Endpoint                          | Method | Description            |
| --------------------------------- | ------ | ---------------------- |
| `/api/users`                      | POST   | Create a new user      |
| `/api/resumes/upload`             | POST   | Upload a resume        |
| `/api/job-descriptions/user/{id}` | POST   | Add job description    |
| `/api/analyses/analyze`           | POST   | Analyze resume-job fit |

---

## ⚠️ Troubleshooting

### Internal Server Error (500)

* Often caused by Gemini API quota limits
* Verify API key and usage limits

### Resume Upload Issues

* Ensure `multipart/form-data` is used
* Check backend logs for errors

### OCR Not Detected

* Ensure Tesseract is installed
* Verify it is added to system PATH

---

## 🚧 Limitations

* No authentication (JWT not implemented)
* AI analysis depends on external API availability
* OCR accuracy depends on input quality

---

## 🔮 Future Improvements

* JWT-based authentication and authorization
* Resume versioning and comparison
* AI response caching for performance
* Admin dashboard
