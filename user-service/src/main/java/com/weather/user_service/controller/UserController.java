package com.weather.user_service.controller;

import com.weather.user_service.dto.request.CreateUserDto;
import com.weather.user_service.dto.response.UserDetailsDto;
import com.weather.user_service.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
public class UserController {
@Autowired
    UserService  userService;
    @PostMapping("/api/user/create")
        public ResponseEntity<UserDetailsDto> createUser(@RequestBody CreateUserDto dto){
           UserDetailsDto userDetails= userService.createUser(dto);
           return new ResponseEntity(userDetails,HttpStatus.OK);
        }
    @GetMapping("/api/user/fetch{id}")
    public ResponseEntity<UserDetailsDto> createUser(@PathVariable UUID id){
        UserDetailsDto userDetails= userService.fetchUserById(id);
        return new ResponseEntity(userDetails,HttpStatus.OK);
    }
}
