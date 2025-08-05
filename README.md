# Student Record Management System

This is a simple Java-based Command Line Interface (CLI) application for managing student records. It allows users to **Add**, **View**, **Update**, and **Delete** student information such as ID, name, and marks.

## Features

- **Add Student:** Create new student records with unique IDs.
- **View Students:** Display all student records in a readable format.
- **Update Student:** Modify existing student’s name and marks.
- **Delete Student:** Remove student records by ID.
- **Input Validation:** Handles invalid inputs gracefully.
- **Simple Menu Driven:** Easy-to-use text menu for interaction.

## Technologies Used

- Java SE (Standard Edition)
- Core Java concepts: Classes, Encapsulation, ArrayList, Loops, Exception Handling

## How to Run

1. Clone or download this repository.
2. Compile the Java files using:
javac Student.java StudentManagementSystem.java

3. Run the program:
java StudentManagementSystem

## Project Structure

- `Student.java`  
Defines the `Student` class with private fields, constructors, getters, setters, and `toString()` method.

- `StudentManagementSystem.java`  
Contains the main class with a menu-driven interface and CRUD operations using an `ArrayList<Student>`.

## Learning Outcomes

- Practice implementing object-oriented programming principles such as encapsulation.
- Use collections (`ArrayList`) to manage dynamic data storage.
- Handle user input and validation in CLI applications.
- Build a menu-driven Java program that performs basic CRUD operations.
