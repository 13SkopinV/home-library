package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.service;

import ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model.Book;
import ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model.Bookcase;
import ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model.Bookshelf;
import ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model.Room;

public class SearchResult {
    private final Room room;
    private final Bookcase bookcase;
    private final Bookshelf bookshelf;
    private final Book book;

    public SearchResult(Room room, Bookcase bookcase, Bookshelf bookshelf, Book book) {
        this.room = room;
        this.bookcase = bookcase;
        this.bookshelf = bookshelf;
        this.book = book;
    }

    public Room getRoom() { return room; }
    public Bookcase getBookcase() { return bookcase; }
    public Bookshelf getBookshelf() { return bookshelf; }
    public Book getBook() { return book; }
}
