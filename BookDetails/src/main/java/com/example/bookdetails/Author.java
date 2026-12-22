package com.example.bookdetails;

import java.util.List;
import java.util.Optional;

public record Author(String id, String firstName, String lastName) {
    private static final List<Author> AUTHORS = List.of(
            new Author("author-1", "Joanne", "Rowling"),
            new Author("author-2", "J.R.R.", "Tolkien"),
            new Author("author-3", "George", "Orwell"),
            new Author("author-4", "Dan", "Brown"),
            new Author("author-5", "Andy", "Hunt"),
            new Author("author-6", "New", "Author")
    );

    public static Optional<Author> getById(String id) {
        return AUTHORS.stream().filter(a -> a.id().equals(id)).findFirst();
    }
}
