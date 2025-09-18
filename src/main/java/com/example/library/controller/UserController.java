package com.example.library.controller;

import com.example.library.dto.UserDto;
import com.example.library.model.BorrowRecord;
import com.example.library.model.User;
import com.example.library.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> register(@Valid @RequestBody UserDto userDto) {
        User user = userService.registerUser(userDto);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping("/{id}/borrows")
    public ResponseEntity<List<BorrowRecord>> borrows(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getBorrowHistory(id));
    }
}


