package com.example.PhonaThon.service;

import com.example.PhonaThon.exception.UserAlreadyExistsException;
import com.example.PhonaThon.exception.UserNotFoundException;
import com.example.PhonaThon.model.User;
import com.example.PhonaThon.repository.DataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private DataRepository repository;

    public User addUser(String id, String name, String department) {
        if (repository.userExists(id)) {
            throw new UserAlreadyExistsException("User with ID " + id + " already exists");
        }

        User user = new User(id, name, department);
        repository.saveUser(user);
        System.out.println("User registered successfully: " + user);
        return user;
    }

    public User getUserById(String userId) {
        return repository.findUserById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + userId));
    }
}