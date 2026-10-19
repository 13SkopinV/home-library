package com.example.library;

import com.example.library.model.Book;
import com.example.library.model.Bookcase;
import com.example.library.model.Bookshelf;
import com.example.library.model.Library;
import com.example.library.model.Room;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Room room0 = new Room("Спальня");
        Room room1 = new Room("");
        Bookcase bookcase = new Bookcase("Шкаф у окна");
        Bookshelf shelf = new Bookshelf("Верхняя полка");

        shelf.addBook(new Book("Война и мир", "Толстой"));
        bookcase.addShelf(shelf);
        room0.addBookcase(bookcase);
        library.addRoom(room0);

        System.out.println(library.getRooms().get(0).getBookcases().get(0).getShelves().get(0).getBooks().get(0).getTitle());
        System.out.println(shelf.getBooks().size()); // должно быть 1
    }
}