package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.JsonStorage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class LibraryJsonStorage {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    static class LibraryData {
        List<RoomData> rooms = new ArrayList<>();
    }

    static class RoomData {
        String name;
        List<BookcaseData> bookcases = new ArrayList<>();
    }

    static class BookcaseData {
        String name;
        List<ShelfData> shelves = new ArrayList<>();
    }

    static class ShelfData {
        String name;
        List<BookData> books = new ArrayList<>();
    }

    static class BookData {
        String title;
        String author;
        boolean taken;
    }

    static LibraryData loadFromFile(String filePath) throws IOException {
        Path path = Path.of(filePath);

        if (!Files.exists(path)) {
            return new LibraryData();
        }

        String jsonString = Files.readString(path);

        if (jsonString.isEmpty()) {
            return new LibraryData();
        }

        return GSON.fromJson(jsonString, LibraryData.class);
    }

    static void saveToFile(LibraryData library, String filePath) throws IOException {
        Path path = Path.of(filePath);

        String jsonString = GSON.toJson(library);

        Files.writeString(path, jsonString);
    }
}