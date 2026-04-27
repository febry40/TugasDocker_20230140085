package com.praktikumdb.deploy.service;

import com.praktikumdb.deploy.repository.UserRepository;
import com.praktikumdb.deploy.model.User;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User addUser(User request) {
        request.setId(UUID.randomUUID().toString());
        return request;
    }
}
