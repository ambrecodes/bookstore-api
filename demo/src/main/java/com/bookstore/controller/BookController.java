package com.bookstore.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/books")
public class BookController {

    // Temporary hard-coded data — real database comes in Module 3
    private final List<String> books = List.of(
        "Clean Code",
        "The Pragmatic Programmer",
        "Designing Data-Intensive Applications"
    );

    @GetMapping
    public List<String> getAllBooks() {
        return books;
    }

    @GetMapping("/{id}")
    public String getBook(@PathVariable int id) {
        return books.get(id);
    }
}