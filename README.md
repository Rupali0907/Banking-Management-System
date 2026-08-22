# 🏦 Banking Management System

A **console-based Banking Management System built using Core Java** that simulates basic banking operations such as user authentication, account management, fund transfer, transaction history, and cheque book requests.

## ✨ Features

* 🔐 Admin & Customer Login
* 👨‍💼 Customer Account Creation
* 💰 Balance Checking
* 💸 Fund Transfer
* 📜 Transaction History
* 📖 Cheque Book Request
* ✅ Admin Cheque Book Approval
* 🚪 Logout functionality

## 🛠️ Technologies Used

* Java
* OOP Concepts
* HashSet
* ArrayList
* HashMap
* LocalDate
* Scanner

## 🏗️ Project Structure

```text
BankManagementSystem/
│
├── entity/
│   ├── User.java
│   └── Transaction.java
│
├── repository/
│   └── UserRepository.java
│
├── service/
│   └── UserService.java
│
├── main/
│   └── Main.java
│
└── README.md
```

## 🔄 Application Flow

```text
Login
  ↓
Check User Role
  ↓
Admin / Customer
  ↓
Perform Banking Operations
  ↓
Logout
```

## 🧠 Concepts Demonstrated

* Object-Oriented Programming
* Encapsulation
* Java Collections Framework
* Stream API
* Layered Architecture
* User Authentication
* Fund Transfer Logic
* Transaction Management

## 💾 Data Storage

The application currently uses **in-memory Java Collections** for storing users, transactions, and cheque book requests.

> Data is not permanently stored in a database.

## 🚀 How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Run `Main.java`.
4. Follow the instructions displayed in the console.

## 🔮 Future Enhancements

* MySQL/PostgreSQL Database
* Password Encryption
* Deposit & Withdrawal
* REST APIs using Spring Boot
* GUI
* Better Exception Handling

## 👩‍💻 Author

**Rupali Srivastava**

Java | Data Engineering | DSA | SQL
