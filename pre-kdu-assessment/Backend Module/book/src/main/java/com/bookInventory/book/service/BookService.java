package com.bookInventory.book.service;

import com.bookInventory.book.repository.BookRepository;
import com.bookInventory.book.model.Book;

import io.micrometer.observation.ObservationFilter;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Optional;

@Service
public class BookService
{
    private final BookRepository repository;

    public BookService(BookRepository repository)
    {
        this.repository = repository;
    }

    public Book addBook(Book book)
    {
        if (book.getTitle() == null || book.getTitle().isBlank())
            throw new IllegalArgumentException("Title is required");

        if (book.getPrice() != null && book.getPrice().signum() < 0)
            throw new IllegalArgumentException("Price cannot be negative");

        return repository.save(book);
    }

    public Optional<Book> getBookById(Long id)
    {
        return repository.findById(id);
    }

    public Collection<Book> getAllBooks() {
        return repository.findAll();
    }

    public Optional<Book> getBookByTitle(String title)
    {
        return repository.findAll()
                .stream()
                .filter(b -> b.getTitle().equalsIgnoreCase(title))
                .findFirst();
    }

    public Optional<Book> getBookByAuthor(String author)
    {
        return repository.findAll()
                .stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .findFirst();
    }
}

