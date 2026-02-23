# User Event System 🚀

A backend system built using **Spring Boot** that demonstrates **real-world backend concepts** such as:

- REST APIs
- PostgreSQL database integration
- Redis caching (cache-aside pattern)
- Kafka event publishing
- Clean layered architecture

---

## 🛠 Tech Stack

1. **Java** (17+)
2. **Spring Boot**
3. **PostgreSQL** – Persistent storage
4. **Redis** – Caching
5. **Apache Kafka** – Event streaming
6. **Maven** – Build tool
7. **Windows OS** (CMD / PowerShell)

---

## ✅ Features Implemented

- User registration REST API
- Fetch all users API
- PostgreSQL persistence (JPA/Hibernate)
- Redis caching (cache-aside pattern for `getAllUsers`)
- Kafka event publishing for user events
- Clean layered architecture (Controller → Service → Repository)

---

## ▶️ Basic Setup (Windows)

1. 🐘 Start PostgreSQL
2. ⚡ Start Redis  <br>
-----cmd: redis-cli.exe
3. 🦓 Start Zookeeper <br>
-----cmd: zookeeper-server-start.bat config\zookeeper.properties
4. 📩 Start Kafka <br>
-----cmd: kafka-server-start.bat config\server.properties
5. ▶️ Run application  