# Student Management System

## Project Description
Student Management System is a console-based Java application developed to manage student records. It allows users to add, view, search, update, and delete student information.

## Features
- Add new students
- View all students
- Search students by ID
- Update student details
- Delete student records
- Prevent duplicate student IDs
- Save and load student data using file handling
- Automatic backup using multithreading
- Input validation and exception handling

## Technologies Used
- Java
- Maven
- IntelliJ IDEA
- Git
- GitHub

## Java Concepts Used
- Classes and Objects
- Constructors and this keyword
- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Interfaces
- Collections (HashMap)
- Exception Handling
- File Handling
- Multithreading

## Project Structure
```text
StudentManagementSystem
├── src
│   ├── model
│   ├── service
│   └── main
├── students.txt
├── students_backup.txt
├── pom.xml
└── README.md
```

## How to Run
1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java and Maven are configured.
4. Open Main.java.
5. Run the Main class.

## Data Storage
Student records are stored in students.txt. The application loads saved records when it starts and creates automatic backups in students_backup.txt.

## Future Improvements
- Add a graphical user interface.
- Connect the application with MySQL.
- Add student login functionality.
- Generate student reports.

## Version
1.0.0

## Author
Rajeev Lodha