package com.substring.auth.auth_app_backend.service;

import com.substring.auth.auth_app_backend.dtos.UserDto;

public interface UserService {

    UserDto createUser(UserDto userDto);

    UserDto getUserByEmail(String email);

    UserDto updateUser(UserDto userDto, String userId);

    UserDto deleteUser(String userId);

    Iterable<UserDto> getALlUser();



}
