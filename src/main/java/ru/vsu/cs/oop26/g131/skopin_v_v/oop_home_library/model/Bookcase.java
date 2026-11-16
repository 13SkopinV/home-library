package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Bookcase {
    private String name;
    private ArrayList<Bookshelf> shelves = new ArrayList<>();

    public Bookcase(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getShelfCount() {
        return shelves.size();
    }

    public Bookshelf getShelf(int idx) {
        return shelves.get(idx);
    }

    public Iterable<Bookshelf> getBookshelf() {
        return Collections.unmodifiableList(shelves);
    }

    public boolean addShelf(Bookshelf shelf) {
        if (shelf == null) {
            return false;
        }
        return shelves.add(shelf);
    }

    public boolean removeShelf(Bookshelf shelf) {
        return shelves.remove(shelf);
    }
}
