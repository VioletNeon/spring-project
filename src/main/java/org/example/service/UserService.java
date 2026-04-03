package org.example.service;

import org.example.domain.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    void registerUser(String username);

    void renameUser(Long id, String newUsername);

    void deleteUser(Long id);

    Optional<User> getUser(Long id);

    List<User> getAllUsers();
}

