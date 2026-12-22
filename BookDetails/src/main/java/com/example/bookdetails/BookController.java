package com.example.bookdetails;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.Optional;

@Controller
public class BookController {

    @QueryMapping
    public Book bookById(@Argument String id) {
        return Book.getById(id).orElse(null);
    }

    @QueryMapping
    public Author authorById(@Argument String id) {
        return Author.getById(id).orElse(null);
    }

    @QueryMapping
    public Category categoryById(@Argument String id) {
        return Category.getById(id).orElse(null);
    }

    @SchemaMapping
    public Author author(Book book) {
        return Author.getById(book.authorId()).orElse(null);
    }

    @SchemaMapping
    public Category category(Book book) {
        return Category.getById(book.categoryId()).orElse(null);
    }

    @MutationMapping
    public Book addBook(@Argument String id,
                        @Argument String name,
                        @Argument int pageCount,
                        @Argument String authorId,
                        @Argument String categoryId) {
        Book newBook = new Book(id, name, pageCount, authorId, categoryId);
        Book.addBook(newBook);
        return newBook;
    }
}
