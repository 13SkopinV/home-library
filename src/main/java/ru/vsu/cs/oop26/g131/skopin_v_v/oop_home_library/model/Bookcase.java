package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model;

import java.util.ArrayList;
import java.util.Collections;

public class Bookcase {
    public static final int NO_LIMIT = -1;

    private String name;
    private int maxShelves = NO_LIMIT;
    private ArrayList<Bookshelf> shelves = new ArrayList<>();

    private Bookcase() {}

    public Bookcase(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getMaxShelves() {
        return maxShelves;
    }

    public boolean setMaxShelves(int maxShelves) {
        if (maxShelves != NO_LIMIT && maxShelves <= 0) return false;
        if (maxShelves != NO_LIMIT && maxShelves < shelves.size()) return false;
        this.maxShelves = maxShelves;
        return true;
    }

    public boolean isFull() {
        if (maxShelves == NO_LIMIT) return false;
        return shelves.size() >= maxShelves;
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
        if (shelf == null || isFull()) return false;
        return shelves.add(shelf);
    }

    public boolean hasTakenBooks() {
        for (Bookshelf shelf : shelves) {
            if (shelf.hasTakenBooks()) return true;
        }
        return false;
    }

    public boolean removeShelf(Bookshelf shelf) {
        if (shelf == null || shelf.hasTakenBooks()) return false;
        return shelves.remove(shelf);
    }
}
