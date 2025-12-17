# 🎬 Movie Management System

**Spring Boot backend + React UI** for managing movies with **CRUD**, **real-time updates**, **mass import**, **import history**, **S3 (MinIO) file storage**, and **load testing** for concurrent requests.

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-6DB33F?logo=springboot\&logoColor=white)
![Java](https://img.shields.io/badge/Java-17%2B-orange?logo=openjdk\&logoColor=white)
![Hibernate](https://img.shields.io/badge/Hibernate-JPA-59666C?logo=hibernate\&logoColor=white)
![Liquibase](https://img.shields.io/badge/Liquibase-Migrations-2962FF?logo=liquibase\&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-DB-336791?logo=postgresql\&logoColor=white)
![MinIO](https://img.shields.io/badge/MinIO-S3%20Storage-C72E49?logo=minio\&logoColor=white)
![Docker Compose](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker\&logoColor=white)
![WebSocket](https://img.shields.io/badge/WebSocket-Realtime-000000?logo=socketdotio\&logoColor=white)
![JMeter](https://img.shields.io/badge/Apache%20JMeter-Load%20Tests-D22128?logo=apachejmeter\&logoColor=white)
![React](https://img.shields.io/badge/React-UI-61DAFB?logo=react\&logoColor=black)
![Vite](https://img.shields.io/badge/Vite-Dev%20Server-646CFF?logo=vite\&logoColor=white)

---

## ✨ What it does

- 🎞️ **Movie CRUD** (create / view / update / delete)

- 📄 **Table UI** with pagination + filters + sorting

- 🔔 **Realtime sync** via WebSocket (changes appear instantly for all clients)

- 📦 **JSON import** from UI (**all-or-nothing transaction**)

- 🧾 **Import history** + download original files (stored in **MinIO**)

- ⚔️ **Concurrency / load testing** with **Apache JMeter** (simulates parallel requests/transactions)

---

## 🧰 Tech Stack

**🖥️ Backend**

* 🌱 Spring Boot
* 🧬 Hibernate (JPA)
* 🧪 Liquibase (migrations)
* 🔔 WebSocket (realtime events)

**🎨 Frontend**

* ⚛️ React
* ⚡ Vite

**🗄️ Storage**

* 🐘 PostgreSQL
* 🪣 MinIO (S3-compatible)

**📦 Infra**

* 🐳 Docker + Docker Compose

**🧪⚔️ Testing**

* 📈 Apache JMeter (concurrent CRUD + imports)

---

## 🖼️ Screenshots (UI preview)

* 🧩 Movies table
  ![Movies table](docs/screenshots/movies-table.png)

* ✅ Create / Update form
  ![Movie form](docs/screenshots/movie-form.png)

* 📥 Import + history
  ![Import log](docs/screenshots/import-log.png)

---

## ▶️ Run (Docker Compose)

### ✅ Prerequisites

* Docker + Docker Compose
* Node.js + npm

### 1) Configure env

Create `.env` in project root (based on `.env.example`)

### 2) Start backend + services

```bash
docker compose up -d --build
```

### 3) Start frontend

```bash
cd frontend
npm install
npm run dev
```

---

## 🧪 Load / Concurrency testing (JMeter)

* 📁 Test plan: [concurrency-tests.jmx](jmeter/concurrency-tests.jmx)
* ✅ Covers concurrent **CRUD** + **imports** + race cases

Run example:

```bash
jmeter -n -t jmeter/concurrency-tests.jmx -l tests/jmeter/results.jtl
```

---

## 🌐 Useful URLs

* 🚀 Backend API: `http://localhost:${APP_PORT}/api`
* 🔌 WebSocket: `ws://localhost:${APP_PORT}/api/ws`
* 🪣 MinIO Console: `http://localhost:${MINIO_CONSOLE_PORT}`
