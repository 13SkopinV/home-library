package com.example.library.ui;

import com.example.library.model.*;

public class ConsoleRenderer {
    public void drawLibrary(Library library) {
        for (Room room : library.getRooms()){
            System.out.println(room.getName());

            for (Bookcase bookcase : room.getBookcases()){
                System.out.println("    " + bookcase.getName());

                for (Bookshelf bookshelf : bookcase.getShelves()){
                    System.out.println("         " + bookshelf.getName());

                    for (Book book : bookshelf.getBooks()){
                        System.out.println("             " + book.getTitle() + " - " + book.getAuthor());
                    }
                }
            }
        }
    }
}
