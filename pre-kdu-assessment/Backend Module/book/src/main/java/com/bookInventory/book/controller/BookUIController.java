package com.bookInventory.book.controller;

import com.bookInventory.book.model.Book;
import com.bookInventory.book.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookUIController
{
    private final BookService service;

    public BookUIController(BookService service)
    {
        this.service = service;
    }

    // Home page
    @GetMapping("/")
    public String home(Model model)
    {
        model.addAttribute("books", service.getAllBooks());
        return "home";
    }

    @GetMapping("/books/new")
    public String showAddForm(Model model)
    {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    @PostMapping("/books")
    public String addBook(@ModelAttribute Book book)
    {
        service.addBook(book);
        return "redirect:/";
    }

    @GetMapping("/books/find")
    public String showFindPage()
    {
        return "find-book";
    }

    @GetMapping("/books/findAuthor")
    public String showFindAuthorPage()
    {
        return "find-book-author";
    }

    @GetMapping("/books/search")
    public String findBookByTitle(@RequestParam String title, Model model)
    {
        return service.getBookByTitle(title)
                .map(book -> {
                    model.addAttribute("book", book);
                    return "find-book";
                })
                .orElseGet(() -> {
                    model.addAttribute("notFound", true);
                    return "find-book";
                });
    }

    @GetMapping("/books/searchAuthor")
    public String findBookByAuthor(@RequestParam String author, Model model)
    {
        return service.getBookByAuthor(author)
                .map(book -> {
                    model.addAttribute("book", book);
                    return "find-book-author";
                })
                .orElseGet(() -> {
                    model.addAttribute("notFound", true);
                    return "find-book-author";
                });
    }
}