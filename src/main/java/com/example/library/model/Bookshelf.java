package com.example.library.model;

import java.util.ArrayList;

public class Bookshelf {
    private String name;
    private ArrayList<Book> books = new ArrayList<>();

    public Bookshelf(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Book> getBooks() {
        return books;
    }

    public void addBook(Book book) {
        books.add(book);
    }
}
