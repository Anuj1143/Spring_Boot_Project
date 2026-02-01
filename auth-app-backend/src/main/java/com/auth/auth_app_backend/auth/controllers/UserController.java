package com.auth.auth_app_backend.auth.controllers;

import com.auth.auth_app_backend.auth.config.AppConstant;
import com.auth.auth_app_backend.auth.payloads.UserDto;
import com.auth.auth_app_backend.auth.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    //create user api
    @PostMapping()
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto){

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userDto));
    }

    //get all user
    @GetMapping
    public ResponseEntity<Iterable<UserDto>>getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    //get user by  email
    @GetMapping("/email/{email}")
    public ResponseEntity<UserDto> getUserByEmail(@PathVariable("email") String email){
        return ResponseEntity.ok(userService.getUserByEmail(email));
    }

    //delete by id
    @DeleteMapping("/{userId}")
    public void deleteUser(@PathVariable("userId") String userId){
        userService.deleteUser(userId);
    }

    //update user
    @PutMapping("/{userId}")
    public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto, @PathVariable("userId") String userId){
     return  ResponseEntity.ok(userService.updateUser(userDto, userId));
    }

    //get user by id

    @GetMapping("/{userId}")
    @PreAuthorize("hasRole('"+ AppConstant.ADMIN_ROLE +"')")
    public ResponseEntity<UserDto> getUserById(@PathVariable("userId") String userId){
        return ResponseEntity.ok(userService.getUserById(userId));
    }
}
