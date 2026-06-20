# 🚀 Employee Management System

A console-based **Employee Management System** built using **Java, JDBC, and MySQL**. This application allows users to perform complete CRUD operations on employee records through an interactive menu-driven interface.

---

## ✨ Features

✅ Add Employee  
✅ View All Employees  
✅ Search Employee by ID  
✅ Update Employee Details  
✅ Delete Employee  
✅ MySQL Database Connectivity  
✅ DAO Design Pattern Implementation  
✅ JDBC Prepared Statements

---

## 🛠️ Tech Stack

| Technology | Usage |
|------------|--------|
| ☕ Java | Core Development |
| 🔗 JDBC | Database Connectivity |
| 🗄️ MySQL | Database |
| 💡 IntelliJ IDEA | IDE |
| 📦 MySQL Connector/J | JDBC Driver |

---

## 📂 Project Structure

```text
Employee-Management-System/
│
├── screenshots/
│   ├── Screenshot 1.png
│   ├── Screenshot 2.png
│   ├── Screenshot 3.png
│   └── Screenshot 4.png
│
└── src/
    └── empapp/
        ├── DBConnection.java
        ├── Employee.java
        ├── EmployeeDaoIntrf.java
        ├── EmployeeDaoImpl.java
        └── Main.java
```

---

## 📸 Screenshots

### 🏠 Main Menu
### ➕ Add Employee

![Main Menu](screenshots/Screenshot%201.png)

### ✏️ Update Employee

![Add Employee](screenshots/Screenshot%202.png)

### 📋 Display Employees

![Display Employees](screenshots/Screenshot%203.png)

### ✏️ Delete Employee

![Update Employee](screenshots/Screenshot%204.png)

---

## 🗄️ Database Setup

### Create Database

```sql
CREATE DATABASE employeedb;
USE employeedb;
```

### Create Table

```sql
CREATE TABLE employee(
    id INT PRIMARY KEY,
    name VARCHAR(45),
    salary INT,
    age INT
);
```

### Insert Sample Data

```sql
INSERT INTO employee VALUES
(1,'Raj',45000,25),
(2,'Raju',50000,27),
(3,'Sai',55000,30);
```

---

## ⚙️ JDBC Configuration

Update the credentials inside `DBConnection.java`:

```java
String url = "jdbc:mysql://localhost:3306/employeedb";
String username = "root";
String password = "your_password";
```

---

## ▶️ How to Run

### 1️⃣ Clone Repository

```bash
git clone https://github.com/AyushMane1229/Employee-Management-System.git
```

### 2️⃣ Open Project

Import the project into IntelliJ IDEA or Eclipse.

### 3️⃣ Add MySQL JDBC Driver

Download and configure **MySQL Connector/J**.

### 4️⃣ Create Database

Run the SQL scripts provided above.

### 5️⃣ Execute Application

Run:

```java
Main.java
```

---

## 📋 Available Operations

| 🔢 Option | 📌 Operation |
|------------|------------|
| 1 | Add Employee |
| 2 | Show All Employees |
| 3 | Search Employee by ID |
| 4 | Update Employee |
| 5 | Delete Employee |
| 6 | Exit |

---

## 🔄 CRUD Operations

### ➕ Create

Add new employee records to the database.

### 🔍 Read

Retrieve all employees or search by employee ID.

### ✏️ Update

Modify employee information such as:
- ID
- Name
- Salary
- Age

### ❌ Delete

Remove employee records from the database.

---

## 🎯 Key Concepts Demonstrated

- ☕ Java Programming
- 🔗 JDBC Connectivity
- 🗄️ MySQL Integration
- 📦 DAO Design Pattern
- 📝 PreparedStatement
- 📊 ResultSet Handling
- 🔄 CRUD Operations
- 🧩 Object-Oriented Programming

---

## 🚀 Future Enhancements

- 🔐 User Authentication
- 🎨 JavaFX GUI
- 🌐 Spring Boot REST API
- 🔍 Search by Name
- 📊 Employee Sorting
- ✅ Input Validation
- 📝 Logging System

---

## 📜 License

This project is created for learning and educational purposes.
