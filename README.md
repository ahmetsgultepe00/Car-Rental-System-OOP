# 🚗 Car Rental System (Java OOP)

A console-based **Car Rental Management System** developed in **Java** using **Object-Oriented Programming (OOP)** principles and **JDBC** for database connectivity.

The system allows management of **cars, customers, and rental transactions** while storing data in a **MySQL database**.

---

## 📌 Project Overview

This project simulates a basic **car rental service** where users can:

- Add and manage cars
- Register customers
- Rent cars for a specific period
- Automatically calculate rental costs
- Return rented vehicles
- View rental history

The application interacts with a **MySQL database** through **JDBC**, ensuring that all data is stored persistently.

---

## 🛠 Technologies Used

- **Java**
- **Object-Oriented Programming (OOP)**
- **JDBC (Java Database Connectivity)**
- **MySQL**
- **Apache NetBeans**

---

## ⚙️ System Features

✔ Add new cars to the system  
✔ Display all available cars  
✔ Register new customers  
✔ Display customer list  
✔ Rent cars for specific date ranges  
✔ Automatic rental cost calculation  
✔ Return rented cars  
✔ Display rental history  

---

## 📂 Project Structure


Car-Rental-System
│
├── Main.java
├── DatabaseConnection.java
├── CarDAO.java
├── CustomerDAO.java
├── RentalDAO.java
└── AddCar.java


### Class Responsibilities

**Main.java**

Handles the user interface through a console menu and manages user input.

**DatabaseConnection.java**

Establishes a connection to the MySQL database using JDBC.

**CarDAO.java**

Handles all database operations related to cars.

Functions:
- Add car
- List cars
- Return car

**CustomerDAO.java**

Handles customer-related database operations.

Functions:
- Add customer
- List customers

**RentalDAO.java**

Manages rental transactions.

Functions:
- Rent car
- Calculate total rental cost
- Store rental information
- List rental history

**AddCar.java**

Provides functionality to add cars to the system database.

---

## 🗄 Database Design

### Car Table

| Column | Description |
|------|-------------|
| CarID | Unique ID of the car |
| Brand | Car brand |
| Model | Car model |
| Year | Production year |
| PricePerDay | Daily rental price |
| Available | Availability status |

---

### Customer Table

| Column | Description |
|------|-------------|
| CustomerID | Unique ID |
| Name | Customer name |
| Phone | Phone number |
| Email | Email address |

---

### Rental Table

| Column | Description |
|------|-------------|
| RentalID | Unique rental ID |
| CarID | Rented car |
| CustomerID | Customer renting the car |
| StartDate | Rental start date |
| EndDate | Rental end date |
| TotalCost | Total rental price |

---

## ▶️ How to Run the Project

### 1️⃣ Install Requirements

- Java JDK
- MySQL
- Apache NetBeans (recommended)

---

### 2️⃣ Create Database

Create a database named:


carrentalsystem


---

### 3️⃣ Configure Database Connection

Edit the database connection in:


DatabaseConnection.java


Example configuration:

```java
private static final String URL = "jdbc:mysql://localhost:3306/carrentalsystem";
private static final String USER = "root";
private static final String PASSWORD = "";
4️⃣ Run the Project

Run Main.java to start the program.

🖥 Example Console Menu
1. Add Car
2. List Cars
3. Rent Car
4. Add Customer
5. List Customers
6. Return Car
7. View Rental History
🚀 Possible Future Improvements

Graphical User Interface (GUI)

Car search and filtering

Login and authentication system

Late return penalties

Admin dashboard

👨‍💻 Author

Ahmet Gültepe

Software Engineering Student

GitHub:
https://github.com/ahmetsgultepe00
