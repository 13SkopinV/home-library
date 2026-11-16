package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model;

import java.util.ArrayList;
import java.util.Collections;

public class Library {
    private ArrayList<Room> rooms = new ArrayList<>();

    public Iterable<Room> getRooms() {
        return Collections.unmodifiableList(rooms);
    }

    public int getRoomCount() {
        return rooms.size();
    }

    public Room getRoom(int index) {
        return rooms.get(index);
    }

    public boolean addRoom(Room room) {
        if (room == null) return false;
        return rooms.add(room);
    }

    public boolean removeRoom(Room room) {
        return rooms.remove(room);
    }
}
