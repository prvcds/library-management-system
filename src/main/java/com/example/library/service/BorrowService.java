package com.example.library.service;

import com.example.library.model.BorrowRecord;

public interface BorrowService {
    BorrowRecord borrowBook(Long userId, Long bookId);
    BorrowRecord returnBook(Long userId, Long bookId);
}


