package com.example.bookdetails;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public record Book(String id, String name, int pageCount, String authorId, String categoryId) {
    private static final List<Book> BOOKS = new ArrayList<>(List.of(
            new Book("book-1", "Harry Potter and the Philosopher's Stone", 223, "author-1", "cat-1"),
            new Book("book-2", "The Fellowship of the Ring", 423, "author-2", "cat-2"),
            new Book("book-3", "1984", 328, "author-3", "cat-3"),
            new Book("book-4", "The Da Vinci Code", 489, "author-4", "cat-2"),
            new Book("book-5", "The Pragmatic Programmer", 352, "author-5", "cat-3")
    ));

    public static Optional<Book> getById(String id) {
        return BOOKS.stream().filter(b -> b.id().equals(id)).findFirst();
    }

    public static void addBook(Book b) {
        BOOKS.add(b);
    }
}
