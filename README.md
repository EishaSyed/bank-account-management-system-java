# Bank Account Management System in Java

A console-based banking application developed in Java that demonstrates core Object-Oriented Programming (OOP) principles, including abstraction, inheritance, polymorphism, and encapsulation.

## Features

* Create **Savings** and **Current** bank accounts
* Deposit and withdraw funds
* Check account balance
* Calculate interest based on account type
* Support overdraft functionality for Current accounts
* Display account details through a menu-driven interface

## Object-Oriented Programming Concepts Demonstrated

* **Abstraction** — `Account` is implemented as an abstract base class
* **Inheritance** — `SavingsAccount` and `CurrentAccount` extend the `Account` class
* **Polymorphism** — `calculateInterest()` is overridden for different account types
* **Encapsulation** — Account data is protected through controlled access methods

## Account Types

| Feature            | Savings Account | Current Account  |
| ------------------ | --------------- | ---------------- |
| Interest Rate      | 5%              | 2%               |
| Overdraft Facility | Not Allowed     | Up to Rs. 10,000 |

## Project Structure

```
Bank-Account-Management-System-Java/
│
├── Account.java          // Abstract base class
├── SavingsAccount.java   // Savings account implementation
├── CurrentAccount.java   // Current account implementation
└── Main.java             // Menu-driven application
```

## What I Learned

* Designing applications using Object-Oriented Programming principles
* Working with abstract classes and abstract methods
* Implementing inheritance and method overriding
* Applying runtime polymorphism in Java
* Building modular and maintainable Java applications

## Technologies Used

* Java
* Object-Oriented Programming (OOP)
* IntelliJ IDEA

## How to Run

1. Download or clone the repository.
2. Open the project in IntelliJ IDEA or any Java IDE.
3. Compile all Java files.
4. Run `Main.java` to start the application.
