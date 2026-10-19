package com.example.library.model;

import java.util.ArrayList;

public class Room {
    private String name;
    private ArrayList<Bookcase> bookcases = new ArrayList<>();

    public Room(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Bookcase> getBookcases() {
        return bookcases;
    }

    public void addBookcase(Bookcase bookcase) {
        bookcases.add(bookcase);
    }
}