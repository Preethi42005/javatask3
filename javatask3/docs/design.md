# Design Overview

## Book
- Represents a library book.
- Encapsulates ISBN, title, author, genre, and availability.
- Provides getters and setters for safe field access.

## Member
- Encapsulates member details and borrowed book list.
- Uses a private `List<Book>` to track borrowed books.
- Provides methods to borrow and return books.
- Returns an unmodifiable list for read-only external access.

## Library
- Manages books and members.
- Provides methods to add books/members, search books, borrow and return books.
- Validates availability before borrowing.
- Supports search by title and author using case-insensitive matching.

## LibrarySystem
- Main entrypoint for the application.
- Loads sample data and presents the menu.
- Handles user interaction, search, borrowing, and returning books.
