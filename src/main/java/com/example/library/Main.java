package com.example.library;

import com.example.library.model.*;
import com.example.library.service.LibraryService;
import com.example.library.ui.ConsoleMenu;
import com.example.library.ui.ConsoleRenderer;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        LibraryService service = new LibraryService(library);
        ConsoleMenu menu = new ConsoleMenu(library, service);
        menu.start();
    }
}