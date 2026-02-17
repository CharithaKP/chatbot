# 🤖 Chatbot Backend (Spring Boot)

A simple backend chatbot built using **Spring Boot**, **JPA**, and **H2 Database**.

This project demonstrates:
- REST API development
- Layered architecture (Controller → Service → Repository)
- JPA entity mapping
- In-memory database integration
- Basic rule-based chatbot logic
- Transaction management

---

## 🚀 Tech Stack

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 In-Memory Database
- Maven
- Lombok

---

## 🧱 Architecture

```
Client
   ↓
Controller (REST API Layer)
   ↓
Service (Business Logic)
   ↓
Repository (Data Access Layer)
   ↓
H2 Database
```

---

## 📌 Features

- ✅ Send chat messages via API
- ✅ Generate rule-based responses
- ✅ Persist conversation history
- ✅ Fetch full conversation history
- ✅ Transactional DB operations
- ✅ SQL logging enabled for debugging

---

## 📂 Project Structure

```
src/main/java/com/example/chatbot
│
├── ChatbotApplication.java
├── ConversationEntity.java
├── ConversationRepository.java
│
├── controller/
│   └── ChatController.java
│
├── service/
│   └── ChatbotService.java
│
└── model/
    ├── ChatRequest.java
    └── ChatResponse.java
```

---

## ⚙️ How to Run Locally

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/CharithaKP/chatbot.git
cd chatbot
```

### 2️⃣ Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or run `ChatbotApplication` directly from your IDE.

The application will start on:

```
http://localhost:8080
```

---

## 🧪 API Endpoints

### 🔹 1. Send Message

**POST** `/chat`

#### Request Body:
```json
{
  "message": "hello"
}
```

#### Response:
```json
{
  "reply": "hello how can I help you"
}
```

---

### 🔹 2. Get Conversation History

**GET** `/chat/history`

#### Response:
```json
[
  {
    "id": 1,
    "userMessage": "bye",
    "botReply": "tata bye bye",
    "createdAt": "2026-02-17T19:41:55"
  }
]
```

---

## 🗄️ Database

This project uses **H2 In-Memory Database**.

### Configuration

```
spring.datasource.url=jdbc:h2:mem:testdb
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Access H2 Console

```
http://localhost:8080/h2-console
```

JDBC URL:
```
jdbc:h2:mem:testdb
```

Username:
```
sa
```

Password:
```
(empty)
```

---

## 🔍 Example cURL Commands

### Send Message

```bash
curl -X POST http://localhost:8080/chat \
-H "Content-Type: application/json" \
-d '{"message":"bye"}'
```

### Get History

```bash
curl http://localhost:8080/chat/history
```

---

## 🧠 What I Learned

- Difference between `msgResponse()` and orchestration method `getReply()`
- Importance of calling correct service methods from controller
- How JPA maps Entities to database tables
- Why `Long` is preferred over primitive `long` for ID fields
- How to debug missing DB inserts using SQL logs
- Transaction management using `@Transactional`

---

## 🚀 Future Improvements

- 🔐 Add user authentication (JWT)
- 👤 Add user-specific conversation tracking
- 📄 Add pagination to history endpoint
- 🤖 Integrate AI API (OpenAI or other LLM)
- 🐳 Dockerize the application
- 🌍 Deploy to cloud platform

---

## 👩‍💻 Author

**Charitha K P**

GitHub: https://github.com/CharithaKP

---

## ⭐ If You Like This Project

Feel free to fork, star ⭐, or contribute!
