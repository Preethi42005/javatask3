package com.library;

import java.util.List;
import java.util.Scanner;

public class LibrarySystem {
    private static final Scanner scanner = new Scanner(System.in);
    private final Library library;

    public LibrarySystem(Library library) {
        this.library = library;
    }

    public static void main(String[] args) {
        Library library = new Library();
        loadSampleData(library);
        new LibrarySystem(library).runMenu();
    }

    private static void loadSampleData(Library library) {
        library.addBook(new Book("9780140449136", "The Odyssey", "Homer", "Classics"));
        library.addBook(new Book("9780307277671", "The Road", "Cormac McCarthy", "Fiction"));
        library.addBook(new Book("9780062315007", "Sapiens", "Yuval Noah Harari", "History"));
        library.addBook(new Book("9780134685991", "Effective Java", "Joshua Bloch", "Programming"));

        library.addMember(new Member("M001", "Asha Patel", "asha.patel@example.com"));
        library.addMember(new Member("M002", "Rohan Singh", "rohan.singh@example.com"));
        library.addMember(new Member("M003", "Mira Sharma", "mira.sharma@example.com"));
    }

    private void runMenu() {
        boolean running = true;
        while (running) {
            printMenu();
            String option = scanner.nextLine().trim();
            switch (option) {
                case "1" -> showAllBooks();
                case "2" -> showAvailableBooks();
                case "3" -> searchBooksByTitle();
                case "4" -> searchBooksByAuthor();
                case "5" -> borrowBook();
                case "6" -> returnBook();
                case "7" -> showMembers();
                case "8" -> running = false;
                default -> System.out.println("Invalid option. Please choose from 1-8.");
            }
            System.out.println();
        }
        System.out.println("Thank you for using the library system.");
    }

    private void printMenu() {
        System.out.println("=== Library Management Menu ===");
        System.out.println("1. List all books");
        System.out.println("2. List available books");
        System.out.println("3. Search books by title");
        System.out.println("4. Search books by author");
        System.out.println("5. Borrow a book");
        System.out.println("6. Return a book");
        System.out.println("7. List members and borrowed books");
        System.out.println("8. Exit");
        System.out.print("Select an option: ");
    }

    private void showAllBooks() {
        printBookList(library.listAllBooks());
    }

    private void showAvailableBooks() {
        printBookList(library.listAvailableBooks());
    }

    private void searchBooksByTitle() {
        System.out.print("Enter title keyword: ");
        String keyword = scanner.nextLine().trim();
        printBookList(library.searchBooksByTitle(keyword));
    }

    private void searchBooksByAuthor() {
        System.out.print("Enter author keyword: ");
        String keyword = scanner.nextLine().trim();
        printBookList(library.searchBooksByAuthor(keyword));
    }

    private void borrowBook() {
        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Enter book ISBN: ");
        String isbn = scanner.nextLine().trim();
        boolean success = library.borrowBook(memberId, isbn);
        if (success) {
            System.out.println("Book borrowed successfully.");
        } else {
            System.out.println("Unable to borrow book. Check member ID, ISBN, or availability.");
        }
    }

    private void returnBook() {
        System.out.print("Enter member ID: ");
        String memberId = scanner.nextLine().trim();
        System.out.print("Enter book ISBN: ");
        String isbn = scanner.nextLine().trim();
        boolean success = library.returnBook(memberId, isbn);
        if (success) {
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Unable to return book. Check member ID or ISBN.");
        }
    }

    private void showMembers() {
        List<Member> members = library.listMembers();
        if (members.isEmpty()) {
            System.out.println("No registered members.");
            return;
        }

        for (Member member : members) {
            System.out.println(member);
            if (!member.getBorrowedBooks().isEmpty()) {
                for (Book book : member.getBorrowedBooks()) {
                    System.out.println("  - " + book.getTitle() + " (" + book.getIsbn() + ")");
                }
            }
        }
    }

    private void printBookList(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        books.forEach(book -> System.out.println(book));
    }
}
