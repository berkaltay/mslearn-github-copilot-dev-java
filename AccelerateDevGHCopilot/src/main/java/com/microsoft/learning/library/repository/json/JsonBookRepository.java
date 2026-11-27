package com.microsoft.learning.library.repository.json;

import com.microsoft.learning.library.domain.Book;
import com.microsoft.learning.library.repository.BookRepository;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

public class JsonBookRepository implements BookRepository {
    private final JsonDataStore jsonDataStore;

    public JsonBookRepository(JsonDataStore jsonDataStore) {
        this.jsonDataStore = jsonDataStore;
    }

    @Override
    public List<Book> searchBooks(String searchInput) {
        jsonDataStore.ensureDataLoaded();

        if (searchInput == null || searchInput.isBlank()) {
            return List.of();
        }

        String query = searchInput.trim().toLowerCase(Locale.ROOT);

        return jsonDataStore.books().stream()
            .filter(book ->
                (book.getTitle() != null && book.getTitle().toLowerCase(Locale.ROOT).contains(query))
                || (book.getAuthor() != null && book.getAuthor().getName() != null
                    && book.getAuthor().getName().toLowerCase(Locale.ROOT).contains(query)))
            .collect(Collectors.toList());
    }
}
