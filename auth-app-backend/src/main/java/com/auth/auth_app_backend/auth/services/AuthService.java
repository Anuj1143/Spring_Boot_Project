package com.auth.auth_app_backend.auth.services;

import com.auth.auth_app_backend.auth.payloads.UserDto;

public interface AuthService {

    UserDto registerUser(UserDto userDto);
}
