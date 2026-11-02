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

    public void removeRoom(Room room) {
        library.getRooms().remove(room);
    }

    public void removeBookcase(Room room, Bookcase bookcase) {
        room.getBookcases().remove(bookcase);
    }

    public void removeBookshelf(Bookcase bookcase, Bookshelf bookshelf) {
        bookcase.getShelves().remove(bookshelf);
    }

    public void removeBook(Bookshelf bookshelf, Book book) {
        bookshelf.getBooks().remove(book);
    }
}
