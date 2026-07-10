# Library Management System

This project is a Java-based library management system with object-oriented design, encapsulation, and a menu-driven user interface.

## Project Structure

- `src/com/library/Book.java` - Book class with ISBN, title, author, genre, and availability.
- `src/com/library/Member.java` - Member class with member ID, name, contact, and borrowed books.
- `src/com/library/Library.java` - Library operations: add/search/borrow/return books and manage members.
- `src/com/library/LibrarySystem.java` - Main program with interactive menu.
- `docs/` - Documentation and class diagrams.
- `sample_data/` - Sample book and member data.

## How to Run

1. Open the project folder in your IDE.
2. Compile the Java source files in `src/com/library/`.
3. Run `com.library.LibrarySystem`.

Example command line:

```bash
cd /Users/preethi/Desktop/javatask3
javac src/com/library/*.java
java -cp src com.library.LibrarySystem
```

## Features

- Proper encapsulation with private fields and public getters/setters.
- Borrowing and returning books with availability validation.
- Search books by title or author.
- Menu-driven interface for library operations.
- Sample data for books and members.
