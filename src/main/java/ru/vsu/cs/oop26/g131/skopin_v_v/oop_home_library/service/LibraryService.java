package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.service;

import ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model.*;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private Library library;

    public LibraryService(Library library) {
        this.library = library;
    }

    public Room addRoom(String name) {
        Room room = new Room(name);
        return library.addRoom(room) ? room : null;
    }

    public Bookcase addBookcase(Room room, String name) {
        if (room == null) return null;
        Bookcase bookcase = new Bookcase(name);
        return room.addBookcase(bookcase) ? bookcase : null;
    }

    public Bookshelf addBookshelf(Bookcase bookcase, String name) {
        if (bookcase == null) return null;
        Bookshelf bookshelf = new Bookshelf(name);
        return bookcase.addShelf(bookshelf) ? bookshelf : null;
    }

    public Book addBook(Bookshelf bookshelf, String title, String author) {
        if (bookshelf == null) return null;
        Book book = new Book(title, author);
        return bookshelf.addBook(book) ? book : null;
    }

    public boolean removeRoom(Room room) {
        return library.removeRoom(room);
    }

    public boolean removeBookcase(Room room, Bookcase bookcase) {
        if (room == null) return false;
        return room.removeBookcase(bookcase);
    }

    public boolean removeBookshelf(Bookcase bookcase, Bookshelf bookshelf) {
        if (bookcase == null) return false;
        return bookcase.removeShelf(bookshelf);
    }

    public boolean removeBook(Bookshelf bookshelf, Book book) {
        if (bookshelf == null) return false;
        return bookshelf.removeBook(book);
    }

    public boolean takeBook(Bookshelf bookshelf, Book book) {
        if (bookshelf == null) return false;
        return bookshelf.takeBook(book);
    }

    public boolean returnBook(Bookshelf bookshelf, Book book) {
        if (bookshelf == null) return false;
        return bookshelf.returnBook(book);
    }

    public boolean setShelfLimit(Bookshelf shelf, int maxBooks) {
        if (shelf == null) return false;
        return shelf.setMaxBooks(maxBooks);
    }

    public boolean setBookcaseLimit(Bookcase bookcase, int maxShelves) {
        if (bookcase == null) return false;
        return bookcase.setMaxShelves(maxShelves);
    }

    public boolean setRoomLimit(Room room, int maxBookcases) {
        if (room == null) return false;
        return room.setMaxBookcases(maxBookcases);
    }

    public boolean setLibraryLimit(int maxRooms) {
        return library.setMaxRooms(maxRooms);
    }

    public List<SearchResult> searchBook(String titleName, String AuthorBook) {
        String lowerT = titleName.toLowerCase();
        String lowerA = AuthorBook.toLowerCase();
        List<SearchResult> results = new ArrayList<>();

        for (Room room : library.getRooms()) {
            for (Bookcase bookcase : room.getBookcases()) {
                for (Bookshelf bookshelf : bookcase.getBookshelf()) {
                    for (Book book : bookshelf.getBooks()) {

                        boolean title = book.getTitle().toLowerCase().contains(lowerT);
                        boolean author = book.getAuthor().toLowerCase().contains(lowerA);

                        if (title && author) {
                            results.add(new SearchResult(room, bookcase, bookshelf, book));
                        }
                    }
                }
            }
        }
        return results;
    }
}

