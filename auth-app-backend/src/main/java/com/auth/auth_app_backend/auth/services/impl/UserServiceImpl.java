package com.auth.auth_app_backend.auth.services.impl;

import com.auth.auth_app_backend.auth.config.AppConstant;
import com.auth.auth_app_backend.auth.payloads.UserDto;
import com.auth.auth_app_backend.auth.entities.Provider;
import com.auth.auth_app_backend.auth.entities.Role;
import com.auth.auth_app_backend.auth.entities.User;
import com.auth.auth_app_backend.exceptions.ResourceNotFoundException;
import com.auth.auth_app_backend.auth.helpers.UserHelper;
import com.auth.auth_app_backend.auth.repositories.RoleRepository;
import com.auth.auth_app_backend.auth.repositories.UserRepository;
import com.auth.auth_app_backend.auth.services.UserService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final RoleRepository roleRepository;
    @Override
    @Transactional
    public UserDto createUser(UserDto userDto) {
       if(userDto.getEmail()==null || userDto.getEmail().isBlank()){
           throw new IllegalArgumentException("Email is required");
       }
       if(userRepository.existsByEmail(userDto.getEmail())){
           throw new IllegalArgumentException("Email is Already exists");
       }
        User user = modelMapper.map(userDto, User.class);
       user.setProvider(userDto.getProvider()!=null ? userDto.getProvider() : Provider.LOCAL);
       //assign the role to new user  for authorization
        //assign the default role
        Role role = roleRepository.findByName("ROLE_" + AppConstant.GUEST_ROLE).orElse(null);
        user.getRoles().add(role);

        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser, UserDto.class);
    }

    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found with this email id"));
        return modelMapper.map(user,UserDto.class);
    }

    @Override
    public UserDto updateUser(UserDto userDto, String userId) {
        UUID uId = UserHelper.parseUUID(userId);
        User existingUser=userRepository.findById(uId).orElseThrow(()->new ResourceNotFoundException("User not found with given Id"));
        //in this project we are not change the email id
        if(userDto.getName()!=null) existingUser.setName(userDto.getName());
        if(userDto.getId()!=null) existingUser.setImage(userDto.getImage());
        if(userDto.getProvider()!=null)existingUser.setProvider(userDto.getProvider());
        //todo: change password updation logic
        if(userDto.getPassword()!=null)existingUser.setPassword(userDto.getPassword());
        existingUser.setEnable(userDto.isEnable());
        existingUser.setUpdatedAt(Instant.now());
        User updatedUser = userRepository.save(existingUser);
        return modelMapper.map(updatedUser,UserDto.class);
    }

    @Override
    @Transactional
    public void deleteUser(String userId) {
      UUID uId=  UserHelper.parseUUID(userId);
        User user = userRepository.findById(uId).orElseThrow(() -> new ResourceNotFoundException("User not found with this Id"));
        userRepository.delete(user);
    }

    @Override
    public UserDto getUserById(String userId) {
        User user = userRepository.findById(UserHelper.parseUUID(userId)).orElseThrow(() -> new ResourceNotFoundException("User not found with this Id"));
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    @Transactional
    public Iterable<UserDto> getAllUsers() {
        return userRepository.findAll().stream().map(user-> modelMapper.map(user, UserDto.class)).toList();
    }
}
