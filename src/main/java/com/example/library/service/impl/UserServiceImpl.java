package com.example.library.service.impl;

import com.example.library.dto.UserDto;
import com.example.library.exception.BadRequestException;
import com.example.library.exception.NotFoundException;
import com.example.library.model.BorrowRecord;
import com.example.library.model.User;
import com.example.library.repository.BorrowRecordRepository;
import com.example.library.repository.UserRepository;
import com.example.library.service.RegistrationStrategy;
import com.example.library.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class UserServiceImpl implements UserService, RegistrationStrategy {

    private final UserRepository userRepository;
    private final BorrowRecordRepository borrowRecordRepository;

    public UserServiceImpl(UserRepository userRepository, BorrowRecordRepository borrowRecordRepository) {
        this.userRepository = userRepository;
        this.borrowRecordRepository = borrowRecordRepository;
    }

    @Override
    public User register(UserDto userDto) {
        return registerUser(userDto);
    }

    @Override
    public User registerUser(UserDto userDto) {
        userRepository.findByEmail(userDto.getEmail()).ifPresent(u -> {
            throw new BadRequestException("Email already registered");
        });
        User user = new User();
        user.setName(userDto.getName());
        user.setEmail(userDto.getEmail());
        user.setRole(userDto.getRole());
        return userRepository.save(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BorrowRecord> getBorrowHistory(Long userId) {
        User user = getById(userId);
        return borrowRecordRepository.findByUser(user);
    }

    @Override
    @Transactional(readOnly = true)
    public User getById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new NotFoundException("User not found"));
    }
}


