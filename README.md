# 📚 Library Management System

A console-based Library Management System developed in Java using Object-Oriented Programming (OOP).

## 📌 Project Overview

This project allows users to manage a library through a simple command-line interface. It demonstrates practical Java programming skills, object-oriented design, collections, and file handling.

## 🚀 Features

- Add new books
- Display all books
- Search books by ID
- Update book information
- Delete books
- Borrow books
- Return books
- Prevent duplicate book IDs
- Save book records to a text file
- Automatically load saved books at startup

## 🛠️ Technologies Used

- Java 21 (OpenJDK)
- Object-Oriented Programming (OOP)
- ArrayList
- Java I/O (FileReader, FileWriter)
- Visual Studio Code
- Git and GitHub

## 📂 Project Structure

```text
Library-Management-System/
├── Book.java
├── Library.java
├── Main.java
├── README.md
└── books.txt
```

## ⚙️ Installation and Setup

Clone the repository:

```bash
git clone https://github.com/jephte-dev/Library-Management-System.git
cd Library-Management-System
```

Compile the project:

```bash
javac Book.java Library.java Main.java
```

Run the application:

```bash
java Main
```

## 💻 Application Menu

```text
==================================
     LIBRARY MANAGEMENT SYSTEM
==================================
1. Add Book
2. Display Books
3. Exit
4. Search Book
5. Update Book
6. Delete Book
7. Borrow Book
8. Return Book
9. Save Books
```

## 💾 Data Persistence

The application stores book information in a local text file called `books.txt`.

- Option 9 saves the current book records.
- Saved books are automatically loaded when the application starts.
- Book information includes ID, title, author, and availability.

## 📚 Skills Demonstrated

- Java programming
- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Constructors, Getters and Setters
- ArrayList and Collections
- CRUD Operations
- Input Validation
- File Handling
- Exception Handling
- Debugging and Testing
- Git and GitHub

## 🔮 Future Improvements

- Member management
- Individual borrowing records
- Database integration with SQLite
- Graphical User Interface (GUI)
- Automated unit testing

## 👨‍💻 Author

**Jephte Legue Momene**

GitHub: https://github.com/jephte-dev

---

Developed as a personal project to improve Java programming and software development skills.