package com.library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Member {
    private String memberId;
    private String name;
    private String contact;
    private List<Book> borrowedBooks;

    public Member(String memberId, String name, String contact) {
        this.memberId = memberId;
        this.name = name;
        this.contact = contact;
        this.borrowedBooks = new ArrayList<>();
    }

    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public List<Book> getBorrowedBooks() {
        return Collections.unmodifiableList(borrowedBooks);
    }

    public void borrowBook(Book book) {
        if (book != null && book.isAvailable()) {
            borrowedBooks.add(book);
            book.setAvailable(false);
        }
    }

    public boolean returnBook(Book book) {
        if (book != null && borrowedBooks.remove(book)) {
            book.setAvailable(true);
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return String.format("Member ID: %s | Name: %s | Contact: %s | Borrowed: %d",
                memberId, name, contact, borrowedBooks.size());
    }
}
