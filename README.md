# Java Basics and Object-Oriented Programming

## Project Overview
This project demonstrates Java programming basics and Object-Oriented Programming (OOP) concepts through a simple Student Management System.

## Objectives
- Understand Java basics.
- Practice loops, conditions, and arrays.
- Implement classes and objects.
- Understand inheritance and polymorphism.
- Use encapsulation with getters and setters.

## Technologies Used
- Java
- IntelliJ IDEA

## Project Structure

```text
Java-Basics-OOP/
│
├── Main.java
├── Person.java
├── Student.java
├── Teacher.java
└── README.md
```

## Features
- Create Student and Teacher objects.
- Store and display student details.
- Calculate average marks.
- Calculate student grades using conditions.
- Use arrays and loops.
- Demonstrate inheritance and method overriding.

## OOP Concepts Used

### 1. Class
A class is a blueprint for creating objects. Person, Student, and Teacher are classes in this project.

### 2. Object
An object is an instance of a class. Student and Teacher objects are created in Main.java.

### 3. Inheritance
Student and Teacher classes inherit properties and methods from the Person class using the `extends` keyword.

### 4. Polymorphism
Method overriding is used to demonstrate polymorphism. Both Student and Teacher have their own implementation of the `displayDetails()` method.

### 5. Encapsulation
Data members are declared private and accessed using public getter and setter methods.

## How to Run the Project

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Compile the Java files.
4. Run Main.java.

### Compile

```bash
javac Main.java Person.java Student.java Teacher.java
```

### Run

```bash
java Main
```

## Output

The program displays:
- Student name, age, and roll number.
- Average marks and grade.
- Teacher name, age, and subject.

## Author
Shivam Bijode

B.Tech – Information Technology
