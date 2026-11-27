package com.microsoft.learning.library.repository.json;

import com.microsoft.learning.library.domain.Author;
import com.microsoft.learning.library.domain.Book;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class JsonBookRepositoryTest {
    private final JsonDataStore jsonDataStore = Mockito.mock(JsonDataStore.class);
    private final JsonBookRepository jsonBookRepository = new JsonBookRepository(jsonDataStore);

    @Test
    void searchBooks_returnsMatchingBooksByTitleCaseInsensitively() {
        Book book = createBook("The Hobbit", null);
        Mockito.when(jsonDataStore.books()).thenReturn(List.of(book));

        List<Book> results = jsonBookRepository.searchBooks("HOBBIT");

        assertEquals(List.of(book), results);
    }

    @Test
    void searchBooks_returnsMatchingBooksByAuthorName() {
        Book book = createBook("The Hobbit", "J. R. R. Tolkien");
        Mockito.when(jsonDataStore.books()).thenReturn(List.of(book));

        List<Book> results = jsonBookRepository.searchBooks("Tolkien");

        assertEquals(List.of(book), results);
    }

    @Test
    void searchBooks_returnsEmptyListWhenNoBooksMatch() {
        Mockito.when(jsonDataStore.books()).thenReturn(List.of(createBook("The Hobbit", "J. R. R. Tolkien")));

        List<Book> results = jsonBookRepository.searchBooks("Dune");

        assertEquals(List.of(), results);
    }

    @Test
    void searchBooks_returnsEmptyListWhenSearchInputIsNull() {
        List<Book> results = jsonBookRepository.searchBooks(null);

        assertEquals(List.of(), results);
    }

    @Test
    void searchBooks_returnsEmptyListWhenSearchInputIsEmpty() {
        List<Book> results = jsonBookRepository.searchBooks("");

        assertEquals(List.of(), results);
    }

    private Book createBook(String title, String authorName) {
        Book book = new Book();
        book.setTitle(title);

        if (authorName != null) {
            Author author = new Author();
            author.setName(authorName);
            book.setAuthor(author);
        }

        return book;
    }
}
