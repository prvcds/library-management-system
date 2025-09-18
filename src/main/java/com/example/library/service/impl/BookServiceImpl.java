package com.example.library.service.impl;

import com.example.library.dto.BookDto;
import com.example.library.exception.NotFoundException;
import com.example.library.model.Book;
import com.example.library.repository.BookRepository;
import com.example.library.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book addBook(BookDto dto) {
        Book book = new Book();
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setAvailableCopies(dto.getAvailableCopies());
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long id, BookDto dto) {
        Book book = getById(id);
        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setAvailableCopies(dto.getAvailableCopies());
        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {
        Book book = getById(id);
        bookRepository.delete(book);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Book> searchBooks(String title, String author) {
        List<Book> results = new ArrayList<>();
        if (title != null && !title.isBlank()) {
            results.addAll(bookRepository.findByTitleContainingIgnoreCase(title));
        }
        if (author != null && !author.isBlank()) {
            results.addAll(bookRepository.findByAuthorContainingIgnoreCase(author));
        }
        return results;
    }

    @Override
    @Transactional(readOnly = true)
    public Book getById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new NotFoundException("Book not found"));
    }
}


