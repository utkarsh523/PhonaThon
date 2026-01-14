package com.example.PhonaThon.controller;

import com.example.PhonaThon.dto.UserRequestDTO;
import com.example.PhonaThon.model.User;
import com.example.PhonaThon.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<User> registerUser(@RequestBody UserRequestDTO request) {
        User user = userService.addUser(
                request.getId(),
                request.getName(),
                request.getDepartment()
        );
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }


    @GetMapping("/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable String userId) {
        User user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }
}