package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bookshelf {
    public static final int NO_LIMIT = -1;

    private String name;
    private int maxBooks = NO_LIMIT;
    private List<Book> books = new ArrayList<>();

    private Bookshelf() {}

    public Bookshelf(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getMaxBooks() {
        return maxBooks;
    }

    public boolean setMaxBooks(int maxBooks) {
        if (maxBooks != NO_LIMIT && maxBooks <= 0) return false;
        if (maxBooks != NO_LIMIT && maxBooks < books.size()) return false;
        this.maxBooks = maxBooks;
        return true;
    }

    public Iterable<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public boolean isFull() {
        if (maxBooks == NO_LIMIT) return false;
        return books.size() >= maxBooks;
    }

    public int getBookCount() {
        return books.size();
    }

    public Book getBook(int idx) {
        return books.get(idx);
    }

    public boolean addBook(Book book) {
        if (book == null || isFull()) return false;
        books.add(book);
        return true;
    }

    public boolean removeBook(Book book) {
        if (book == null || book.isTaken()) return false;
        return books.remove(book);
    }

    public boolean hasTakenBooks() {
        for (Book book : books) {
            if (book.isTaken()) return true;
        }
        return false;
    }

    public boolean takeBook(Book book) {
        if (book == null || !books.contains(book) || book.isTaken()) return false;
        book.setTaken(true);
        return true;
    }

    public boolean returnBook(Book book) {
        if (book == null || !books.contains(book) || !book.isTaken()) return false;
        book.setTaken(false);
        return true;
    }
}
