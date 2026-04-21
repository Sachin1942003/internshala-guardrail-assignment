# 🚀 Backend Engineering Assignment - Guardrail System

## 📌 Overview
This project is a Spring Boot microservice designed to act as a central API gateway with guardrails, ensuring safe and controlled interactions between users and bots.

It uses:
- PostgreSQL for persistent storage
- Redis for real-time processing, concurrency control, and caching

---

## 🛠 Tech Stack
- Java 17
- Spring Boot 3.x
- PostgreSQL
- Redis (Spring Data Redis)
- Maven
- Docker (for local setup)

---

## 📂 Project Structure
assignment-internshala/
│
├── src/
├── pom.xml
├── docker-compose.yml
├── README.md
├── postman_collection.json
├── mvnw
├── mvnw.cmd
├── .mvn/

---

## ⚙️ Features

### ✅ Core APIs
- Create Post → POST /api/posts
- Add Comment → POST /api/posts/{postId}/comments
- Like Post → POST /api/posts/{postId}/like

---

## 🔥 Redis Virality Engine

Virality score is updated in real-time:

- Bot Reply → +1
- Human Comment → +50
- Human Like → +20

Stored as:
post:{postId}:virality_score

---

## 🔒 Guardrails (Concurrency Safe)

### 1. Horizontal Cap (Bot Limit)
- Max 100 bot comments per post
- Implemented using Redis INCR (atomic operation)
- If exceeded → API returns 429 Too Many Requests

---

### 2. Vertical Cap (Depth Limit)
- Maximum comment depth = 20
- Requests exceeding this are rejected

---

### 3. Cooldown Cap
- A bot cannot interact with the same user within 10 minutes
- Implemented using Redis keys with TTL

---

## 🔔 Notification System (Smart Batching)

### Redis Throttling
- First interaction → Immediate notification
- Next interactions within 15 minutes → Stored in Redis list

Key:
user:{id}:pending_notifs

---

### Scheduler (CRON Job)
- Runs every 5 minutes
- Aggregates stored notifications
- Logs summary:

Summarized Push Notification: Bot X and [N] others interacted with your posts.

---

## ⚡ Thread Safety & Concurrency Handling

Thread safety is guaranteed using Redis atomic operations:

- INCR ensures atomic increment for bot count
- Prevents race conditions under concurrent requests
- Even with 200 concurrent bot requests, count never exceeds 100

Additional design:
- Fully stateless (no in-memory storage like HashMap)
- Redis acts as distributed lock system
- Database writes occur only after Redis validation

---

## 🐳 Running the Project

Step 1: Start PostgreSQL and Redis
docker-compose up

Step 2: Run Spring Boot application
./mvnw spring-boot:run

---

## 📮 API Endpoints

POST /api/posts  
POST /api/posts/{id}/comments  
POST /api/posts/{id}/like  

---

## 🧪 Testing

Import postman_collection.json into Postman.

Recommended testing order:
1. Create Post
2. Add Comment (User)
3. Add Comment (Bot)
4. Test Cooldown (same bot twice)
5. Test Bot Limit (repeat >100 times)
6. Test Notification batching (different bots)

---

## 🎯 Key Highlights

- Redis-based atomic guardrails
- Concurrency-safe API design
- Notification batching using Redis + Scheduler
- Fully stateless backend
- Clean layered architecture

---

## 📌 Conclusion

This project demonstrates:
- Distributed state management using Redis
- Handling concurrency in high-load systems
- Scalable backend design using Spring Boot