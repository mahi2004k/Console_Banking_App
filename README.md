# 🏦 Console Banking Application (Java OOP)

A simple **console-based banking application** built using **Java** to demonstrate strong understanding of **Object-Oriented Programming (OOP) principles**.

This project focuses on implementing real-world banking operations while applying core Java concepts like:

- Encapsulation
- Inheritance
- Polymorphism
- Abstraction

---

## 📌 Project Overview

The Console Banking Application simulates a basic banking system where users can:

- Create bank accounts
- Deposit money
- Withdraw money
- View account balance
- Manage customers and accounts

The main objective of this project is to demonstrate how OOP concepts are applied in real-world software design.

---

# 🚀 Features

✅ Create new customer accounts  
✅ Support multiple account types  
✅ Deposit money into accounts  
✅ Withdraw money securely  
✅ Check account balance  
✅ Display account details  
✅ Menu-driven console interface  

---

# 🛠️ Technologies Used

- **Java**
- **Object-Oriented Programming (OOP)**
- **Java Collections Framework**
- **Console Input/Output**

---

# 📂 Project Structure

Console-Banking-App
│
├── src
│ │
│ ├── Account.java
│ ├── SavingsAccount.java
│ ├── CurrentAccount.java
│ ├── Customer.java
│ ├── Bank.java
│ └── Main.java
│
└── README.md


---

# 🧠 OOP Concepts Demonstrated

## 1. Abstraction

An abstract `Account` class is created that defines common account operations.

Example:

```java
abstract class Account {

    protected double balance;

    public abstract void withdraw(double amount);

    public void deposit(double amount){
        balance += amount;
    }
}