package com.example.library.controller;

import com.example.library.dto.BorrowActionDto;
import com.example.library.model.BorrowRecord;
import com.example.library.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BorrowController {

    private final BorrowService borrowService;

    public BorrowController(BorrowService borrowService) {
        this.borrowService = borrowService;
    }

    @PostMapping("/borrow/{bookId}")
    public ResponseEntity<BorrowRecord> borrow(@PathVariable Long bookId, @Valid @RequestBody BorrowActionDto dto) {
        return ResponseEntity.ok(borrowService.borrowBook(dto.getUserId(), bookId));
    }

    @PostMapping("/return/{bookId}")
    public ResponseEntity<BorrowRecord> returnBook(@PathVariable Long bookId, @Valid @RequestBody BorrowActionDto dto) {
        return ResponseEntity.ok(borrowService.returnBook(dto.getUserId(), bookId));
    }
}


