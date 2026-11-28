package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model;

import java.util.ArrayList;
import java.util.Collections;

public class Room {
    public static final int NO_LIMIT = -1;

    private String name;
    private int maxBookcases = NO_LIMIT;
    private ArrayList<Bookcase> bookcases = new ArrayList<>();

    private Room() {}

    public Room(String name) {
        this.name = name;
    }

    public int getMaxBookcases() {
        return maxBookcases;
    }

    public boolean setMaxBookcases(int maxBookcases) {
        if (maxBookcases != NO_LIMIT && maxBookcases <= 0) return false;
        if (maxBookcases != NO_LIMIT && maxBookcases < bookcases.size()) return false;
        this.maxBookcases = maxBookcases;
        return true;
    }

    public boolean isFull() {
        if (maxBookcases == NO_LIMIT) return false;
        return bookcases.size() >= maxBookcases;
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
        if (bookcase == null || isFull()) return false;
        return bookcases.add(bookcase);
    }

    public boolean hasTakenBooks() {
        for (Bookcase bookcase : bookcases) {
            if (bookcase.hasTakenBooks()) return true;
        }
        return false;
    }

    public boolean removeBookcase(Bookcase bookcase) {
        if (bookcase == null || bookcase.hasTakenBooks()) return false;
        return bookcases.remove(bookcase);
    }
}