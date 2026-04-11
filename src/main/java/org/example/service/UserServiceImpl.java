package org.example.service;

import org.example.domain.User;
import org.example.repository.UserDao;
import org.example.exception.ValidationException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

@Service
public class UserServiceImpl implements UserService {
    private final UserDao userDao;

    public UserServiceImpl(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public void registerUser(String username) throws ValidationException {
        validateUsername(username);

        User user = new User();
        user.setUsername(username);

        userDao.create(user);

        System.out.println("User created: " + user.getUsername());
    }

    @Override
    public void renameUser(Long id, String newUserName) throws ValidationException {
        validateUsername(newUserName);
        Optional<User> optionalUser = userDao.findById(id);

        if (optionalUser.isPresent()) {
            User user = optionalUser.get();
            user.setUsername(newUserName);

            userDao.update(user);
            System.out.println("User updated: " + user.getUsername());
        }
    }

    @Override
    public void deleteUser(Long id) {
        userDao.delete(id);

        System.out.println("User with id: " + id + " is removed");
    }

    @Override
    public Optional<User> getUser(Long id) {
        return userDao.findById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userDao.findAll();
    }

    private void validateUsername(String username) {
        if (username == null || username.isEmpty()) {
            throw new ValidationException("Username must not be empty.");
        }

        if (username.length() < 3 || username.length() > 30) {
            throw new ValidationException("Username must be at least 3 characters and at most 30 characters long.");
        }

        if (!Pattern.matches("^[a-zA-Z0-9_]+$", username)) {
            throw new ValidationException("Username can only contain letters, digits, and underscores.");
        }
    }
}
