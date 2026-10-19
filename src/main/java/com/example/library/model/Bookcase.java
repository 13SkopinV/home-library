package com.example.library.model;

import java.util.ArrayList;

public class Bookcase {
    private String name;
    private ArrayList<Bookshelf> shelves = new ArrayList<>();

    public Bookcase (String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Bookshelf> getShelves() {
        return shelves;
    }

    public void addShelf (Bookshelf shelf){
        shelves.add(shelf);
    }
}
