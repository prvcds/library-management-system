package com.example.library.service;

import com.example.library.dto.BookDto;
import com.example.library.model.Book;

import java.util.List;

public interface BookService {
    Book addBook(BookDto dto);
    Book updateBook(Long id, BookDto dto);
    void deleteBook(Long id);
    List<Book> getAllBooks();
    List<Book> searchBooks(String title, String author);
    Book getById(Long id);
}


