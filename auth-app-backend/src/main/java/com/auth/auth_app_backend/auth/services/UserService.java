package com.auth.auth_app_backend.auth.services;

import com.auth.auth_app_backend.auth.payloads.UserDto;

public interface    UserService {
    //create User
    UserDto createUser(UserDto userDto);

    //get User by email id
    UserDto getUserByEmail(String email);

    //update USer
    UserDto updateUser(UserDto userDto, String userId);

    //delete user
    void deleteUser(String userId);

    //get user by id
    UserDto getUserById(String userId);

    //get All Users
    Iterable<UserDto> getAllUsers();


}
