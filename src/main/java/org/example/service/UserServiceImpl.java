package org.example.service;

import lombok.extern.slf4j.Slf4j;
import org.example.domain.User;
import org.example.repository.UserRepository;
import org.example.exception.ValidationException;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public User registerUser(String username) throws ValidationException {
        validateUsername(username);

        User user = new User();
        user.setUsername(username);

        var savedUser = userRepository.save(user);

        log.info("User created with name {} and id: {}.", savedUser.getUsername(), savedUser.getId());

        return savedUser;
    }

    @Override
    public void renameUser(Long id, String newUserName) throws ValidationException {
        validateUsername(newUserName);
        Optional<User> optionalUser = userRepository.findById(id);

        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setUsername(newUserName);

            userRepository.save(user);
            log.info("User updated: {}", user.getUsername());
        }
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);

        log.info("User with id: {} is removed", id);
    }

    @Override
    public Optional<User> getUser(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    private void validateUsername(String username) {
        if (username == null || username.isEmpty()) {
            throw new ValidationException("Username must not be empty.");
        }

        if (username.length() < 3 || username.length() > 30) {
            throw new ValidationException("Username must be at least 3 characters and at most 30 characters long.");
        }

        if (!Pattern.matches("^[a-zA-Zа-яА-ЯёЁ0-9_]+$", username)) {
            throw new ValidationException("Username can only contain letters, digits, and underscores.");
        }
    }
}
