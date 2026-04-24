package com.sproutlogic.backend.service;

import com.sproutlogic.backend.dto.LoginRequest;
import com.sproutlogic.backend.dto.UserDto;

import com.sproutlogic.backend.dto.PageResponseDto;

public interface UserService {
    UserDto registerUser(UserDto userDto);

    UserDto login(LoginRequest loginRequest);

    UserDto getUserById(Long userId);

    UserDto updateUser(Long userId, UserDto userDto);

    PageResponseDto<UserDto> getAllUsers(int pageNo, int pageSize, String sortBy, String sortDir); // for Admin

    void deleteUser(Long userId); // for Admin
}
