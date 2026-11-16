package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bookshelf {
    private final int MAX_BOOK = 5;
    private String name;
    private List<Book> books = new ArrayList<>();

    public Bookshelf(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Iterable<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public boolean isFull() {
        return books.size() >= MAX_BOOK;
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
        return books.remove(book);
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
