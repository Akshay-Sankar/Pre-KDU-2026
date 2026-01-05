package com.bookInventory.book.repository;


import com.bookInventory.book.model.Book;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class BookRepository
{
    private final Map<Long, Book> store = new HashMap<>();
    private long idCounter = 1;

    public Book save(Book book)
    {
        book.setId(idCounter++);
        store.put(book.getId(), book);

        return book;
    }

    public Optional<Book> findById(Long id)
    {
        return Optional.ofNullable(store.get(id));
    }

    public Collection<Book> findAll() {
        return store.values();
    }
}

