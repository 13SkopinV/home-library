package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model;

public class Book {
    private final String title;
    private final String author;
    private boolean taken;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isTaken() { return taken; }

    void setTaken(boolean taken) {
        this.taken = taken;
    }
}