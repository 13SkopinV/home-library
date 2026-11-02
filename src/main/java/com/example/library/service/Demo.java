package com.example.library.service;

import com.example.library.model.*;

public class Demo {

    public static void fill(LibraryService s) {
        // Гостиная
        Room living = s.addRoom("Гостиная");
        Bookcase livingBig = s.addBookcase(living, "Большой шкаф");
        Bookshelf classics = s.addBookshelf(livingBig, "Классика");
        s.addBook(classics, "Война и мир", "Толстой");
        s.addBook(classics, "Анна Каренина", "Толстой");
        s.addBook(classics, "Преступление и наказание", "Достоевский");
        s.addBook(classics, "Идиот", "Достоевский");

        Bookshelf poetry = s.addBookshelf(livingBig, "Поэзия");
        s.addBook(poetry, "Евгений Онегин", "Пушкин");
        s.addBook(poetry, "Стихотворения", "Лермонтов");

        Bookcase livingSmall = s.addBookcase(living, "Тумба у дивана");
        Bookshelf magazines = s.addBookshelf(livingSmall, "Верхняя полка");
        s.addBook(magazines, "Мастер и Маргарита", "Булгаков");
        s.addBook(magazines, "Собачье сердце", "Булгаков");

        // Спальня
        Room bedroom = s.addRoom("Спальня");
        Bookcase window = s.addBookcase(bedroom, "Шкаф у окна");
        Bookshelf fantasy = s.addBookshelf(window, "Фантастика");
        s.addBook(fantasy, "Дюна", "Герберт");
        s.addBook(fantasy, "Основание", "Азимов");
        s.addBook(fantasy, "Солярис", "Лем");

        Bookshelf detective = s.addBookshelf(window, "Детективы");
        s.addBook(detective, "Убийство в Восточном экспрессе", "Кристи");
        s.addBook(detective, "Собака Баскервилей", "Дойл");

        // Кабинет
        Room study = s.addRoom("Кабинет");
        Bookcase work = s.addBookcase(study, "Рабочий стеллаж");
        Bookshelf prog = s.addBookshelf(work, "Программирование");
        s.addBook(prog, "Java. Полное руководство", "Шилдт");
        s.addBook(prog, "Чистый код", "Мартин");
        s.addBook(prog, "Head First Java", "Сьерра");
    }
}