package com.example.library;

import com.example.library.model.Bookcase;
import com.example.library.model.Bookshelf;
import com.example.library.model.Library;
import com.example.library.model.Room;
import com.example.library.service.LibraryService;
import com.example.library.ui.ConsoleRenderer;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        LibraryService service = new LibraryService(library);

        Room room = service.addRoom("Спальня");
        Bookcase bookcase = service.addBookcase(room, "Шкаф у окна");
        Bookshelf shelf = service.addBookshelf(bookcase, "Верхняя полка");
        Bookshelf shelf1 = service.addBookshelf(bookcase, "Нижняя полка");
        service.addBook(shelf, "Война и мир", "Толстой");
        service.addBook(shelf1, "Пивная война", "Мазелов");
        new ConsoleRenderer().drawLibrary(library);


    }
}