# 📘 Java Based Student Database Management System

This is a **customized Student Database Management System (DBMS)** developed in **Core Java** using **Object-Oriented Programming** concepts and **Linked List** as the backend storage structure. It simulates basic SQL operations without using any external database.

---

## 🚀 Features & Supported Queries

This project supports several operations similar to SQL commands:

| SQL Query                                  | Java Method                              |
|--------------------------------------------|------------------------------------------|
| `INSERT INTO student VALUES(...)`          | `InsertIntoTable(Name, City, Marks)`     |
| `SELECT * FROM student`                    | `SelectStarFrom()`                       |
| `SELECT * FROM student WHERE city = ...`   | `SelectStarFromWhereCity(city)`         |
| `SELECT * FROM student WHERE name = ...`   | `SelectStarFromName(name)`              |
| `SELECT COUNT(marks) FROM student`         | `SelectCount()`                          |
| `SELECT SUM(marks) FROM student`           | `SelectSum()`                            |
| `SELECT AVG(marks) FROM student`           | `SelectAvg()`                            |
| `SELECT MAX(marks) FROM student`           | `SelectMax()`                            |
| `SELECT MIN(marks) FROM student`           | `SelectMin()`                            |
| `UPDATE student SET city = ... WHERE rno`  | `UpdateCity(rno, newCity)`               |
| `DELETE FROM student WHERE rno = ...`      | `DeleteFrom(rno)`                        |

---

## 💻 Technologies Used

- Java (Core)
- Object-Oriented Programming (OOP)
- Linked List (Custom Implementation)
- No external database

---

## 📁 Project Structure

