# Employee Payroll & Leave Management System

A complete Spring Boot web application that manages employee registration, login, leave requests, and payroll generation.  
Includes session-based authentication and a fully functional Thymeleaf UI.

---

## 🚀 Features

### 👤 **Employee Module**
- Employee registration  
- Secure login (Session-based)  
- Dashboard  
- View personal payroll  
- Apply for leave  

### 📝 **Leave Management**
- Apply leave  
- View leave status  
- Admin approval (extendable)

### 💰 **Payroll Management**
- Generate payroll  
- Auto-calculate net salary  
- View payroll history  

---

## 🛠️ Tech Stack

| Layer | Technology |
|------|------------|
| Backend | Spring Boot (MVC), Hibernate (JPA), Java 21 |
| Frontend | Thymeleaf, Bootstrap 5 |
| Database | MySQL 8 |
| Build Tool | Maven |
| Authentication | HttpSession |

---

## 📁 **Project Structure**

```text
src/main/java/com/payroll/employee_payroll
│
├── controller
│   ├── AuthUIController.java
│   ├── UIController.java
│   ├── EmployeeController.java
│   ├── LeaveController.java
│   └── PayrollController.java
│
├── entity
│   ├── Employee.java
│   ├── LeaveRequest.java
│   └── Payroll.java
│
├── repository
│   ├── EmployeeRepository.java
│   ├── LeaveRequestRepository.java
│   └── PayrollRepository.java
│
├── service
│   ├── EmployeeService.java
│   ├── LeaveRequestService.java
│   └── PayrollService.java
│
└── service/impl
    ├── EmployeeServiceImpl.java
    ├── LeaveRequestServiceImpl.java
    └── PayrollServiceImpl.java
```

### `src/main/resources/templates/`

```text
templates/
│── login.html
│── register.html
│── dashboard.html
│── apply-leave.html
│── view-leaves.html
│── generate-payroll.html
│── view-payrolls.html
```

---

## 🗄️ **Database Tables**

### **1. employees**
| Column | Type |
|--------|------|
| id | BIGINT (PK) |
| name | VARCHAR |
| email | VARCHAR |
| password | VARCHAR |
| department | VARCHAR |
| designation | VARCHAR |
| salary | DOUBLE |

### **2. leave_requests**
| Column | Type |
|--------|------|
| id | BIGINT (PK) |
| start_date | DATE |
| end_date | DATE |
| reason | VARCHAR |
| status | VARCHAR |
| employee_id | FK → employees.id |

### **3. payrolls**
| Column | Type |
|--------|------|
| id | BIGINT (PK) |
| month | VARCHAR |
| basic_salary | DOUBLE |
| hra | DOUBLE |
| allowances | DOUBLE |
| deductions | DOUBLE |
| net_salary | DOUBLE |
| created_at | DATE |
| employee_id | FK |

---

## 🔗 API Endpoints (REST)

### **Employee APIs**
```
POST /employees/register
POST /employees/login
GET  /employees
GET  /employees/{id}
```

### **Leave APIs**
```
POST /leaves/apply
GET  /leaves
PUT  /leaves/{id}?status=APPROVED
```

### **Payroll APIs**
```
POST /payrolls/generate
GET  /payrolls
GET  /payrolls/{id}
```

---

## 🧪 Running the Project

### 1️⃣ Configure `application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/payroll_db
spring.datasource.username=root
spring.datasource.password=root
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.thymeleaf.cache=false
```

### 2️⃣ Run Application

```
mvn spring-boot:run
```

---

## 🧑‍💼 **How to Use**
1. Open browser → `http://localhost:8080`
2. Register new employee
3. Login
4. Access dashboard:
   - Apply Leave  
   - View Leaves  
   - Generate Payroll  
   - View Payrolls  

---

## 📦 GitHub Instructions

To push this project:

```bash
git init
git add .
git commit -m "Initial Commit"
git branch -M master
git remote add origin https://github.com/USERNAME/REPO.git
git push -u origin master --force
```

---

