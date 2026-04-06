# Finance Dashboard Backend

## 📌 Overview
This project is a backend system for a Finance Dashboard application.  
It manages users, financial records, and provides summary analytics with role-based access control.

---

## 🎯 Objective
- Manage users with roles
- Perform CRUD operations on financial records
- Provide dashboard summary analytics
- Implement role-based access control

---

## 🛠️ Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 / MySQL
- Lombok
- Validation API

---

## 📁 Project Structure
```
com.financeapp.financedashboard
│
├── controller
│   ├── UserController.java
│   ├── RecordController.java
│   └── DashboardController.java
│
├── service
│   ├── UserService.java
│   ├── RecordService.java
│   └── DashboardService.java
│
├── repository
│   ├── UserRepository.java
│   └── RecordRepository.java
│
├── model
│   ├── User.java
│   ├── FinancialRecord.java
│   ├── Role.java
│   └── Type.java
│
├── security
│   └── RoleBasedAccess.java
│
└── FinanceDashboardApplication.java
```

---

## 👥 Roles and Access Control

| Role     | Permissions |
|----------|------------|
| ADMIN    | Full access (users + records) |
| ANALYST  | View records + dashboard |
| VIEWER   | Restricted |

---

## 🔗 API Endpoints

### 👤 User APIs

| Method | Endpoint | Description | Access |
|--------|---------|------------|--------|
| POST | /users?role=ADMIN | Create a new user (ADMIN, ANALYST, VIEWER) | ADMIN |
| GET  | /users?role=ADMIN | Retrieve all users | ADMIN |

---

### 💰 Record APIs

| Method | Endpoint | Description | Access |
|--------|---------|------------|--------|
| POST   | /records?role=ADMIN | Create a financial record | ADMIN |
| GET    | /records?role=ANALYST | Get all financial records | ADMIN, ANALYST |
| PUT    | /records/{id}?role=ADMIN | Update a record by ID | ADMIN |
| DELETE | /records/{id}?role=ADMIN | Delete a record by ID | ADMIN |

---

### 📊 Dashboard API

| Method | Endpoint | Description | Access |
|--------|---------|------------|--------|
| GET | /dashboard/summary?role=ANALYST | Get financial summary (income, expense, balance, category-wise) | ADMIN, ANALYST |

---

## ⚙️ Setup Instructions

### 1. Clone the Repository

```bash
git clone https://github.com/Yashukrishna/finance-dashboard-backend.git
```

### 2. Navigate to Project Directory

```bash
cd finance-dashboard-backend
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

### 4. Access APIs

Base URL:

```bash
http://localhost:8080
```

