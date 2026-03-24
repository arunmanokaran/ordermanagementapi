package com.arun.ordermanagementapi.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arun.ordermanagementapi.dto.UserDTO;
import com.arun.ordermanagementapi.entity.User;
import com.arun.ordermanagementapi.service.UserService;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/users")
public class UserController {
    
    private final UserService userService;
    private final UserDTO userDTO;

    public UserController(UserService userService, UserDTO userDTO) {
        this.userService = userService;
        this.userDTO = userDTO;
    }

    @PostMapping("/")
    public ResponseEntity<?> createUser(@RequestBody UserDTO entity) {
        try {
            UserDTO user = userService.createUser(entity);
            return ResponseEntity.ok(user);
        } catch (Exception e) {
            return ResponseEntity.status(404).body("An error occurred: " + e.getMessage());
        }
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(404).body("User not found");
        }
    }

    @GetMapping("/age/{age}")
    public ResponseEntity<?> getMethodName(@PathVariable int age) {
        List<User> user = userService.getUserByAgeGreaterThan(age);
        if (user != null) {
            return ResponseEntity.ok(user);
        } else {
            return ResponseEntity.status(404).body("User not found");
        }
    }
    
}
