package com.lms.domain.user.service;

import com.lms.domain.user.dto.UserDto;

import java.util.List;

public interface UserService {

    List<UserDto> getAllUsers();

    UserDto getUserById(Long id);

    UserDto createUser(UserDto request);

    UserDto updateUser(Long id, UserDto request);

    void deleteUser(Long id);
}
