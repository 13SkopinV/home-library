package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model;

import java.util.ArrayList;
import java.util.Collections;

public class Room {
    private String name;
    private ArrayList<Bookcase> bookcases = new ArrayList<>();

    public Room(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Iterable<Bookcase> getBookcases() {
        return Collections.unmodifiableList(bookcases);
    }

    public int getBookcaseCount() {
        return bookcases.size();
    }

    public Bookcase getBookcase(int idx) {
        return bookcases.get(idx);
    }

    public boolean addBookcase(Bookcase bookcase) {
        if (bookcase == null) return false;
        return bookcases.add(bookcase);
    }

    public boolean removeBookcase(Bookcase bookcase) {
        return bookcases.remove(bookcase);
    }
}