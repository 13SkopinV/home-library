package com.example.library.service;

import com.example.library.model.*;

public class LibraryService {
    private Library library;

    public LibraryService(Library library) {
        this.library = library;
    }

    public Room addRoom(String name) {
        Room room = new Room(name);
        library.addRoom(room);
        return room;
    }

    public Bookcase addBookcase(Room room, String name) {
        Bookcase bookcase = new Bookcase(name);
        room.addBookcase(bookcase);
        return bookcase;
    }

    public Bookshelf addBookshelf(Bookcase bookcase, String name){
        Bookshelf bookshelf = new Bookshelf(name);
        bookcase.addShelf(bookshelf);
        return bookshelf;
    }

    public Book addBook(Bookshelf bookshelf, String title, String author) {
        Book book = new Book(title, author);
        bookshelf.addBook(book);
        return book;
    }
}
