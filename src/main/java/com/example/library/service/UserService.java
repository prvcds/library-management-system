package com.example.library.service;

import com.example.library.dto.UserDto;
import com.example.library.model.BorrowRecord;
import com.example.library.model.User;

import java.util.List;

public interface UserService {
    User registerUser(UserDto userDto);
    List<BorrowRecord> getBorrowHistory(Long userId);
    User getById(Long id);
}


