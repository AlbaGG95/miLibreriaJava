package org.example;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();

        books.add(new Book(
                "Clean Code",
                "Guia de buenas practicas para escribir codigo limpio.",
                "9780132350884",
                "Robert C. Martin",
                39.99
        ));
        books.add(new Book(
                "Effective Java",
                "Consejos practicos para programar mejor en Java.",
                "9780134685991",
                "Joshua Bloch",
                45.50
        ));
        books.add(new Book(
                "Head First Java",
                "Introduccion amigable a Java para principiantes.",
                "9780596009205",
                "Kathy Sierra",
                29.95
        ));
        books.add(new Book(
                "Java: The Complete Reference",
                "Manual completo del lenguaje Java.",
                "9781260463415",
                "Herbert Schildt",
                55.00
        ));
        books.add(new Book(
                "Thinking in Java",
                "Explicacion profunda de conceptos orientados a objetos.",
                "9780131872486",
                "Bruce Eckel",
                42.75
        ));

        System.out.println("=== LIBROS INICIALES ===");
        for (Book book : books) {
            System.out.println(book);
            System.out.println("------------------------------");
        }

        Book bookToUpdate = books.get(2);
        bookToUpdate.setTitle("Java Basico para Todos");
        bookToUpdate.setDescription("Version actualizada para empezar desde cero en Java.");
        bookToUpdate.setIsbn("9780000000003");
        bookToUpdate.setWriter("Ana Lopez");
        bookToUpdate.setPrice(24.99);

        System.out.println("=== LIBRO MODIFICADO (3ro) ===");
        System.out.println(bookToUpdate);
    }
}
