package com.example.store_clothers.service.impl;

import com.example.store_clothers.domain.entity.User;
import com.example.store_clothers.domain.repository.UserRepository;
import com.example.store_clothers.dto.user.UserDto;
import com.example.store_clothers.dto.user.UserResponseDto;
import com.example.store_clothers.mapper.UserMapper;
import com.example.store_clothers.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public List<UserResponseDto> getUserList() {
        return userRepository.findAll().stream()
                .map(user -> userMapper.toDto(user))
                .toList();
    }

    @Override
    public UserResponseDto getUser(UUID id) {
        return userRepository.findById(id)
                .map(user -> userMapper.toDto(user))
                .orElseThrow(() -> new RuntimeException("Пользователь не найден!"));
    }

    @Override
    public UUID createUser(UserDto dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Пользователь с таким email уже существует!");
        }
        return userRepository.save(
                userMapper.toEntity(dto)
        ).getId();
    }

    @Override
    public UserResponseDto updateUser(UUID id, UserDto dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден!"));

        userMapper.updateEntity(user, dto);

        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public UUID deleteUser(UUID id) {
        userRepository.deleteById(id);
        return id;
    }
}
