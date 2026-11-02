package com.example.library;

import com.example.library.model.*;
import com.example.library.service.Demo;
import com.example.library.service.LibraryService;
import com.example.library.ui.ConsoleMenu;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        LibraryService service = new LibraryService(library);
        Demo.fill(service);
        ConsoleMenu menu = new ConsoleMenu(library, service);
        menu.start();
    }
}