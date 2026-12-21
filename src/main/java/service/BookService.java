package com.example.library_management.service;

import org.springframework.stereotype.Service;
import com.example.library_management.entity.Book;
import com.example.library_management.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // <--- This annotation is crucial! It tells Spring to create this object.
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // Get all books for the dashboard
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    // Save or Update a book
    public void save(Book book) {
        bookRepository.save(book);
    }

    // Find a single book by ID
    public Book findById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    // Delete a book
    public void deleteById(Long id) {
        bookRepository.deleteById(id);
    }
}