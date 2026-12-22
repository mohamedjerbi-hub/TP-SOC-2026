package com.example.bookdetails;

import java.util.List;
import java.util.Optional;

public record Category(String id, String type, String description) {
    private static final List<Category> CATEGORIES = List.of(
            new Category("cat-1", "Fantasy", "Magical worlds and adventures"),
            new Category("cat-2", "Adventure", "Journeys and quests"),
            new Category("cat-3", "Science Fiction", "Futuristic and speculative"),
            new Category("cat-4", "Mystery", "Detective and thriller"),
            new Category("cat-5", "Programming", "Software development topics")
    );

    public static Optional<Category> getById(String id) {
        return CATEGORIES.stream().filter(c -> c.id().equals(id)).findFirst();
    }
}
