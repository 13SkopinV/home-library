package ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.JsonStorage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import ru.vsu.cs.oop26.g131.skopin_v_v.oop_home_library.model.Library;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class LibraryJsonStorage {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final String DEFAULT_TEMPLATE = "/default_library.json";

    public static void extractTemplateTo(String destinationPath) throws IOException {
        try (InputStream templateStream = LibraryJsonStorage.class.getResourceAsStream(DEFAULT_TEMPLATE)) {
            if (templateStream == null) {
                throw new IOException("Шаблон не найден в ресурсах: " + DEFAULT_TEMPLATE);
            }
            Files.copy(templateStream, Path.of(destinationPath), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    public static Library loadFromFile(String filePath) throws IOException {
        Path path = Path.of(filePath);

        if (!Files.exists(path)) {
            extractTemplateTo(filePath);
        }

        String jsonContent = Files.readString(path);
        if (jsonContent.isBlank()) {
            return new Library();
        }

        return GSON.fromJson(jsonContent, Library.class);
    }

    public static void saveToFile(Library library, String filePath) throws IOException {
        Path path = Path.of(filePath);
        String jsonContent = GSON.toJson(library);
        Files.writeString(path, jsonContent);
    }
}