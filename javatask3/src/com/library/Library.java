package com.library;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public List<Book> getBooks() {
        return new ArrayList<>(books);
    }

    public List<Member> getMembers() {
        return new ArrayList<>(members);
    }

    public void addBook(Book book) {
        if (book != null && findBookByISBN(book.getIsbn()).isEmpty()) {
            books.add(book);
        }
    }

    public void addMember(Member member) {
        if (member != null && findMemberById(member.getMemberId()).isEmpty()) {
            members.add(member);
        }
    }

    public Optional<Book> findBookByISBN(String isbn) {
        return books.stream()
                .filter(book -> book.getIsbn().equalsIgnoreCase(isbn))
                .findFirst();
    }

    public Optional<Member> findMemberById(String memberId) {
        return members.stream()
                .filter(member -> member.getMemberId().equalsIgnoreCase(memberId))
                .findFirst();
    }

    public List<Book> searchBooksByTitle(String query) {
        String normalized = normalize(query);
        return books.stream()
                .filter(book -> normalize(book.getTitle()).contains(normalized))
                .collect(Collectors.toList());
    }

    public List<Book> searchBooksByAuthor(String query) {
        String normalized = normalize(query);
        return books.stream()
                .filter(book -> normalize(book.getAuthor()).contains(normalized))
                .collect(Collectors.toList());
    }

    public boolean borrowBook(String memberId, String isbn) {
        Optional<Member> memberOpt = findMemberById(memberId);
        Optional<Book> bookOpt = findBookByISBN(isbn);

        if (memberOpt.isPresent() && bookOpt.isPresent()) {
            Member member = memberOpt.get();
            Book book = bookOpt.get();
            if (book.isAvailable()) {
                member.borrowBook(book);
                return true;
            }
        }
        return false;
    }

    public boolean returnBook(String memberId, String isbn) {
        Optional<Member> memberOpt = findMemberById(memberId);
        Optional<Book> bookOpt = findBookByISBN(isbn);

        if (memberOpt.isPresent() && bookOpt.isPresent()) {
            Member member = memberOpt.get();
            Book book = bookOpt.get();
            return member.returnBook(book);
        }
        return false;
    }

    public List<Book> listAvailableBooks() {
        return books.stream()
                .filter(Book::isAvailable)
                .collect(Collectors.toList());
    }

    public List<Book> listAllBooks() {
        return new ArrayList<>(books);
    }

    public List<Member> listMembers() {
        return new ArrayList<>(members);
    }

    private String normalize(String value) {
        return value == null ? "" : value.toLowerCase(Locale.ROOT).trim();
    }
}
