package org.example.repository;

import org.example.domain.User;

import java.util.List;
import java.util.Optional;

public interface UserDao {
    void create(User user);

    void update(User user);

    void delete(Long id);

    Optional<User> findById(Long id);

    List<User> findAll();
}

