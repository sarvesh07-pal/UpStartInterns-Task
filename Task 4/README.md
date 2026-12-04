# Student Management System

## Project Overview

The Student Management System is a menu-driven Java application that helps manage student records. It allows users to enrol students, assign marks, calculate grades, search student details, and generate student reports.

The application uses Object-Oriented Programming concepts and file handling to store student information permanently.

## Features

- Enrol new students
- Prevent duplicate student IDs
- Assign marks to students
- Automatically calculate grades
- Search students using Student ID
- Generate student reports
- Save student data in a text file
- Load previously saved student data when the program starts

## Technologies Used

- Java
- OOP Concepts
- ArrayList
- Interface
- File Handling
- Exception Handling

## Project Structure

```text
Task4/
├── Gradable.java
├── Student.java
├── StudentManager.java
├── StudentSystem.java
├── students.txt
└── README.md
```

## Class Hierarchy and Responsibilities

### 1. Gradable.java

An interface that declares the `calculateGrade()` method.

### 2. Student.java

Implements the Gradable interface. Stores student ID, name, marks, and grade. Calculates grades based on marks.

### 3. StudentManager.java

Manages student records using an ArrayList. Handles enrolment, grading, searching, report generation, and file operations.

### 4. StudentSystem.java

Contains the main method and menu-driven interface. Accepts user input and calls the appropriate StudentManager methods.

### 5. students.txt

Stores student records in a text file. Each line contains the student ID, name, and marks separated by a pipe (`|`).

## Grade Criteria

| Marks    | Grade |
| -------- | ----- |
| 90–100   | A     |
| 75–89    | B     |
| 60–74    | C     |
| 35–59    | D     |
| Below 35 | F     |

## How to Run

1. Open the Task4 folder in VS Code.
2. Open the terminal in that folder.
3. Compile the Java files:

```bash
javac Gradable.java Student.java StudentManager.java StudentSystem.java
```

4. Run the application:

```bash
java StudentSystem
```

## Concepts Demonstrated

- Classes and Objects
- Encapsulation
- Interfaces
- Method Overriding
- ArrayList
- Loops and Switch Statements
- Exception Handling
- File Reading and Writing

## Learning Outcome

This project demonstrates how to build a menu-driven Java application using OOP, collections, and file handling.
