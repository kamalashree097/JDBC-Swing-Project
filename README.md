# IT Participants Management System (Java Swing + MySQL)

## Overview

This is a simple desktop application built using **Java Swing** that allows you to manage IT event participants. The system performs basic **CRUD operations** (Create, Read, Update, Delete) using a **MySQL database**.

It provides a graphical user interface (GUI) to:

* Add new participants
* View all participants
* Update participant details
* Delete participant records

---

## Features

* User-friendly GUI using Swing
* Table view for displaying records
* Insert, Update, Delete operations
* Auto-refresh after every operation
* Form field clearing option
* Row selection to auto-fill input fields

---

## Technologies Used

* Java (Swing, AWT)
* JDBC (Java Database Connectivity)
* MySQL Database

---

## Database Setup

### 1. Create Database

```sql
CREATE DATABASE kamali;
```

### 2. Use Database

```sql
USE kamali;
```

### 3. Create Table

```sql
CREATE TABLE it_participants (
    reg_num VARCHAR(20) PRIMARY KEY,
    event_name VARCHAR(50),
    ph_num VARCHAR(15),
    dept VARCHAR(50),
    pay_price INT,
    name VARCHAR(100)
);
```

---

## Configuration

Update database credentials in the code if needed:

```java
static final String DB_URL = "jdbc:mysql://localhost:3306/kamali";
static final String USER = "root";
static final String PASS = "1234567890";
```

---

## How to Run

1. Install Java (JDK 8 or above)
2. Install MySQL Server
3. Add MySQL Connector JAR to your project
4. Compile the program:

```bash
javac ParticipantsSwing.java
```

5. Run the program:

```bash
java ParticipantsSwing
```

---

## Application Layout

* **Top Panel:** Input fields (Reg Num, Event, Phone, Dept, Price, Name)
* **Center Panel:** JTable displaying participant data
* **Bottom Panel:** Buttons (Insert, Update, Delete, Clear)

---

## Functionalities

### Insert

* Adds a new participant to the database

### Update

* Updates selected participant details using Reg Num

### Delete

* Deletes a participant using Reg Num

### Clear

* Clears all input fields

### Table Selection

* Clicking a row fills the form fields automatically

---

## Error Handling

* Displays error messages using dialog boxes
* Handles database connection and SQL exceptions

---

## Notes

* Ensure MySQL service is running
* Ensure correct table structure before running
* `reg_num` must be unique

---

## Future Improvements

* Input validation (phone number, price, etc.)
* Search functionality
* Sorting and filtering
* Export to Excel/PDF
* Login authentication system

---

## Author

Developed as a simple Java Swing + JDBC project for learning CRUD operations.
