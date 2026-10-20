package com.example.library.ui;

import com.example.library.model.*;
import com.example.library.service.LibraryService;

import java.util.Scanner;

public class ConsoleMenu {
    private Library library;
    private LibraryService libraryService;
    private Scanner scanner = new Scanner(System.in);
    private ConsoleRenderer renderer = new ConsoleRenderer();

    public ConsoleMenu(Library library, LibraryService libraryService) {
        this.library = library;
        this.libraryService = libraryService;
    }

    public void start() {
        while (true) {
            System.out.println("1. ОТРИСОВКА ДЕРЕВА");
            System.out.println("2. ДОБАВИТЬ КОМНАТУ");
            System.out.println("3. ВЫХОД");
            System.out.print("Выберите цифру: ");
            String input = scanner.nextLine();

            if (input.equals("1")) {
                renderer.drawLibrary(library);
                System.out.println(" ");

            } else if (input.equals("2")) {
                System.out.print("Введите название комнаты: ");
                String inputName = scanner.nextLine();
                libraryService.addRoom(inputName);
                System.out.println("Комната добавлена");
                System.out.println(" ");

            } else if (input.equals("3")) {
                return;
            }
        }
    }
}
