package com.example.latestproject.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.latestproject.entity.Book;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByTitleStartingWithIgnoreCase(String prefix);
    List<Book> findByAuthor(String author);
    List<Book> findByAuthorContainingIgnoreCase(String keyword);
}