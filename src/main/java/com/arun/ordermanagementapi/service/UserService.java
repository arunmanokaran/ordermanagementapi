package com.arun.ordermanagementapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.arun.ordermanagementapi.dto.UserDTO;
import com.arun.ordermanagementapi.entity.User;
import com.arun.ordermanagementapi.exception.UserAlreadyExist;
import com.arun.ordermanagementapi.repository.UserRepository;

@Service
public class UserService {
    
    private final UserRepository userRepository;
    private final UserDTO userDTO;

    public UserService(UserRepository userRepository, UserDTO userDTO) {
        this.userRepository = userRepository;
        this.userDTO = userDTO;
    }

    public UserDTO createUser(UserDTO userDTO) {
        if ( getUserByEmail(userDTO.getEmail()) == null) {
            User user = new User();
            user.setName(userDTO.getName());
            user.setEmail(userDTO.getEmail());
            user.setAge(userDTO.getAge());
            userRepository.save(user);
            return userDTO;
        } else {
            throw new UserAlreadyExist("Email already exists");
        }
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public List<User> getUserByAgeGreaterThan(int age) {
        return userRepository.findByAgeGreaterThan(age);
    }
}
