package org.example.service;

import lombok.extern.slf4j.Slf4j;
import org.example.domain.User;
import org.example.repository.UserRepository;
import org.example.exception.ValidationException;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    @Override
    public User registerUser(String username) throws ValidationException {
        User user = new User();
        user.setUsername(username);

        var savedUser = userRepository.save(user);

        log.info("User created with name {} and id: {}.", savedUser.getUsername(), savedUser.getId());

        return savedUser;
    }

    @Override
    public void renameUser(Long id, String newUserName) throws ValidationException {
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
}
