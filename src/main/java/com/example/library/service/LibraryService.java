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

    public Bookshelf addBookshelf(Bookcase bookcase, String name) {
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

    public void searchBook(String titleName, String AuthorBook) {
        String lowerT = titleName.toLowerCase();
        String lowerA = AuthorBook.toLowerCase();

        boolean foundBook = false;
        for (Room room : library.getRooms()) {
            for (Bookcase bookcase : room.getBookcases()) {
                for (Bookshelf bookshelf : bookcase.getShelves()) {
                    for (Book book : bookshelf.getBooks()) {
                        boolean title = book.getTitle().toLowerCase().contains(lowerT);
                        boolean author = book.getAuthor().toLowerCase().contains(lowerA);

                        if ((title = true)|| (author = true)) {
                            System.out.println("Книга: " + titleName + " Автор: " + AuthorBook + "найдена!");
                            System.out.println("Ее местоположение: " + room.getName() + " " + bookcase.getName() + " " + bookshelf.getName());
                            System.out.println(" ");
                            foundBook = true;
                        } else {
                            System.out.println("Не нашлась");
                        }
                    }
                }
            }
        }
    }
}
