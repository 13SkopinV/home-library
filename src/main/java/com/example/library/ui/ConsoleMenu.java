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
            System.out.println("3. ДОБАВИТЬ ШКАФ");
            System.out.println("4. ДОБАВИТЬ ПОЛКУ");
            System.out.println("5. ДОБАВИТЬ КНИГУ");
            System.out.println("6. УДАЛИТЬ КОМНАТУ");
            System.out.println("7. УДАЛИТЬ ШКАФ");
            System.out.println("8. УДАЛИТЬ ПОЛКУ");
            System.out.println("9. УДАЛИТЬ КНИГУ");
            System.out.println("10. ПОИСК КНИГИ");
            System.out.println("0. ВЫХОД");
            System.out.print("Выберите цифру: ");
            String input = scanner.nextLine().trim();

            if (input.equals("1")) {
                renderer.drawLibrary(library);
            } else if (input.equals("2")) {
                addRoom();
            } else if (input.equals("3")) {
                addBookcase();
            } else if (input.equals("4")) {
                addBookshelf();
            } else if (input.equals("5")) {
                addBook();
            } else if (input.equals("6")) {
                removeRoom();
            } else if (input.equals("7")) {
                removeBookcase();
            } else if (input.equals("8")) {
                removeBookshelf();
            } else if (input.equals("9")) {
                removeBook();
            } else if (input.equals("10")) {
                scrBook();
            } else if (input.equals("0")) {
                return;
            } else {
                System.out.println("Нет такого пункта");
            }
            System.out.println(" ");
        }
    }

    private void scrBook() {
        String title = readText("Введите название книги: ");
        String author = readText("Введите автора книги: ");
        libraryService.searchBook(title, author);
    }

    private void addRoom() {
        String name = readText("Введите название комнаты: ");
        libraryService.addRoom(name);
        System.out.println("Комната добавлена");
    }

    private void addBookcase() {
        Room room = chooseRoom();
        if (room == null) return;
        String name = readText("Введите название шкафа: ");
        libraryService.addBookcase(room, name);
        System.out.println("Шкаф добавлен");
    }

    private void addBookshelf() {
        Room room = chooseRoom();
        if (room == null) return;
        Bookcase bookcase = chooseBookcase(room);
        if (bookcase == null) return;
        String name = readText("Введите название полки: ");
        libraryService.addBookshelf(bookcase, name);
        System.out.println("Полка добавлена");
    }

    private void addBook() {
        Room room = chooseRoom();
        if (room == null) return;
        Bookcase bookcase = chooseBookcase(room);
        if (bookcase == null) return;
        Bookshelf bookshelf = chooseBookshelf(bookcase);
        if (bookshelf == null) return;
        String title = readText("Введите название книги: ");
        String author = readText("Введите автора: ");
        libraryService.addBook(bookshelf, title, author);
        System.out.println("Книга добавлена");
    }

    private void removeRoom() {
        Room room = chooseRoom();
        if (room == null) return;
        libraryService.removeRoom(room);
        System.out.println("Комната удалена");
    }

    private void removeBookcase() {
        Room room = chooseRoom();
        if (room == null) return;
        Bookcase bookcase = chooseBookcase(room);
        if (bookcase == null) return;
        libraryService.removeBookcase(room, bookcase);
        System.out.println("Шкаф удалён");
    }

    private void removeBookshelf() {
        Room room = chooseRoom();
        if (room == null) return;
        Bookcase bookcase = chooseBookcase(room);
        if (bookcase == null) return;
        Bookshelf bookshelf = chooseBookshelf(bookcase);
        if (bookshelf == null) return;
        libraryService.removeBookshelf(bookcase, bookshelf);
        System.out.println("Полка удалена");
    }

    private void removeBook() {
        Room room = chooseRoom();
        if (room == null) return;
        Bookcase bookcase = chooseBookcase(room);
        if (bookcase == null) return;
        Bookshelf bookshelf = chooseBookshelf(bookcase);
        if (bookshelf == null) return;
        Book book = chooseBook(bookshelf);
        if (book == null) return;
        libraryService.removeBook(bookshelf, book);
        System.out.println("Книга удалена");
    }

    private String readText(String txt) {
        while (true) {
            System.out.print(txt);
            String text = scanner.nextLine().trim();
            if (!text.isEmpty()) {
                return text;
            }
            System.out.println("Не может быть пустым");
        }
    }

    private int readIndex(int size) {
        while (true) {
            System.out.print("Номер: ");
            try {
                int number = Integer.parseInt(scanner.nextLine().trim());
                if (number >= 1 && number <= size) {
                    return number - 1;
                }
            } catch (NumberFormatException e) {
                System.out.println("Неверный номер");
            }
            return -1;
        }
    }

    private Room chooseRoom() {
        if (library.getRooms().isEmpty()) {
            System.out.println("Сначала добавьте комнату");
            return null;
        }
        System.out.println("Выберите комнату:");
        for (int i = 0; i < library.getRooms().size(); i++) {
            System.out.println((i + 1) + ". " + library.getRooms().get(i).getName());
        }
        int index = readIndex(library.getRooms().size());
        if (index == -1) return null;
        return library.getRooms().get(index);
    }

    private Bookcase chooseBookcase(Room room) {
        if (room.getBookcases().isEmpty()) {
            System.out.println("В этой комнате нет шкафов");
            return null;
        }
        System.out.println("Выберите шкаф:");
        for (int i = 0; i < room.getBookcases().size(); i++) {
            System.out.println((i + 1) + ". " + room.getBookcases().get(i).getName());
        }
        int index = readIndex(room.getBookcases().size());
        if (index == -1) return null;
        return room.getBookcases().get(index);
    }

    private Bookshelf chooseBookshelf(Bookcase bookcase) {
        if (bookcase.getShelves().isEmpty()) {
            System.out.println("В этом шкафу нет полок");
            return null;
        }
        System.out.println("Выберите полку:");
        for (int i = 0; i < bookcase.getShelves().size(); i++) {
            System.out.println((i + 1) + ". " + bookcase.getShelves().get(i).getName());
        }
        int index = readIndex(bookcase.getShelves().size());
        if (index == -1) return null;
        return bookcase.getShelves().get(index);
    }

    private Book chooseBook(Bookshelf bookshelf) {
        if (bookshelf.getBooks().isEmpty()) {
            System.out.println("На этой полке нет книг");
            return null;
        }
        System.out.println("Выберите книгу:");
        for (int i = 0; i < bookshelf.getBooks().size(); i++) {
            Book b = bookshelf.getBooks().get(i);
            System.out.println((i + 1) + ". " + b.getTitle() + " - " + b.getAuthor());
        }
        int index = readIndex(bookshelf.getBooks().size());
        if (index == -1) return null;
        return bookshelf.getBooks().get(index);
    }
}
