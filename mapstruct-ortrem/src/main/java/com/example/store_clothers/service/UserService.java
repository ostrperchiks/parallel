package com.example.store_clothers.service;

import com.example.store_clothers.dto.user.UserDto;
import com.example.store_clothers.dto.user.UserResponseDto;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<UserResponseDto> getUserList();

    UserResponseDto getUser(UUID id);

    UUID createUser(UserDto dto);

    UserResponseDto updateUser(UUID id, UserDto dto);

    UUID deleteUser(UUID id);
}
