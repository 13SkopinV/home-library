package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model;

public class Book {
    private String title;
    private String author;
    private boolean flagTaken;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public boolean isTaken() {
        return flagTaken;
    }

    public void setTaken(boolean taken) {
        this.flagTaken = flagTaken;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }
}
