package com.example.library.service.impl;

import com.example.library.exception.BadRequestException;
import com.example.library.model.Book;
import com.example.library.model.BorrowRecord;
import com.example.library.model.User;
import com.example.library.repository.BookRepository;
import com.example.library.repository.BorrowRecordRepository;
import com.example.library.repository.UserRepository;
import com.example.library.service.BorrowService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class BorrowServiceImpl implements BorrowService {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public BorrowServiceImpl(UserRepository userRepository, BookRepository bookRepository, BorrowRecordRepository borrowRecordRepository) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
        this.borrowRecordRepository = borrowRecordRepository;
    }

    @Override
    public BorrowRecord borrowBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new BadRequestException("Invalid user"));
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new BadRequestException("Invalid book"));
        if (book.getAvailableCopies() <= 0) {
            throw new BadRequestException("No copies available");
        }
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        BorrowRecord record = new BorrowRecord();
        record.setUser(user);
        record.setBook(book);
        record.setBorrowDate(LocalDateTime.now());
        bookRepository.save(book);
        return borrowRecordRepository.save(record);
    }

    @Override
    public BorrowRecord returnBook(Long userId, Long bookId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new BadRequestException("Invalid user"));
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new BadRequestException("Invalid book"));
        BorrowRecord record = borrowRecordRepository.findAll().stream()
                .filter(r -> r.getUser().getId().equals(user.getId()) && r.getBook().getId().equals(book.getId()) && r.getReturnDate() == null)
                .findFirst()
                .orElseThrow(() -> new BadRequestException("No active borrow found for this user and book"));

        record.setReturnDate(LocalDateTime.now());
        book.setAvailableCopies(book.getAvailableCopies() + 1);
        bookRepository.save(book);
        return borrowRecordRepository.save(record);
    }
}


