package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model;

import java.util.ArrayList;
import java.util.Collections;

public class Library {
    public static final int NO_LIMIT = -1;

    private int maxRooms = NO_LIMIT;
    private ArrayList<Room> rooms = new ArrayList<>();

    public int getMaxRooms() {
        return maxRooms;
    }

    public boolean setMaxRooms(int maxRooms) {
        if (maxRooms != NO_LIMIT && maxRooms <= 0) return false;
        if (maxRooms != NO_LIMIT && maxRooms < rooms.size()) return false;
        this.maxRooms = maxRooms;
        return true;
    }

    public boolean isFull() {
        if (maxRooms == NO_LIMIT) return false;
        return rooms.size() >= maxRooms;
    }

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
        if (room == null || isFull()) return false;
        return rooms.add(room);
    }

    public boolean removeRoom(Room room) {
        if (room == null || room.hasTakenBooks()) return false;
        return rooms.remove(room);
    }
}
