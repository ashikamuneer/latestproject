package com.example.latestproject.service;


import org.springframework.stereotype.Service;

import com.example.latestproject.entity.Book;
import com.example.latestproject.repository.BookRepository;

import java.util.List;

@Service
public class BookService {
    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public List<Book> findAll() { return repo.findAll(); }

    public Book save(Book book) { return repo.save(book); }
}