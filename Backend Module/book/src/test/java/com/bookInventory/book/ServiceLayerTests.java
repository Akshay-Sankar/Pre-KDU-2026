package com.bookInventory.book;

import com.bookInventory.book.model.Book;
import com.bookInventory.book.repository.BookRepository;
import com.bookInventory.book.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BookServiceTest
{
    private BookService service;

    @BeforeEach
    void setup()
    {
        service = new BookService(new BookRepository());
    }

    @Test
    void addBook_successfullyAddsBook()
    {
        Book book = new Book(null, "Clean Code", "Robert Martin", BigDecimal.valueOf(500));
        Book saved = service.addBook(book);

        assertNotNull(saved.getId());
        assertEquals("Clean Code", saved.getTitle());
    }

    @Test
    void addBook_withoutTitle_throwsException()
    {
        Book book = new Book(null, "", "Author", BigDecimal.TEN);
        assertThrows(IllegalArgumentException.class, () -> service.addBook(book));
    }

    @Test
    void getBookById_existingBook_returnsBook()
    {
        Book saved = service.addBook(new Book(null, "Effective Java", "Joshua Bloch", BigDecimal.valueOf(600)));

        assertTrue(service.getBookById(saved.getId()).isPresent());
    }

    @Test
    void getBookById_nonExistingBook_returnsEmpty()
    {
        assertTrue(service.getBookById(999L).isEmpty());
    }
}
