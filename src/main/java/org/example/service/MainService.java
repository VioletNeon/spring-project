package org.example.service;

import org.example.domain.User;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class MainService implements CommandLineRunner {
    private final UserService userService;

    @Override
    public void run(String... args) {
        log.info("✅ Список пользователей после инициализации бд: {}", showUsersInDb());

        var additionalUser = userService.registerUser("Вячеслав");

        log.info("✅ После добавления нового пользователя {}", showUsersInDb());

        Optional<User> savedUser = userService.getUser(additionalUser.getId());

        if (savedUser.isPresent()) {
            userService.renameUser(savedUser.get().getId(), "Иван");

            log.info("✅ После переименования {}", showUsersInDb());

            userService.getAllUsers().forEach(it -> {
                log.info(it.toString());
            });
        }

        Optional<User> renamedUser = userService.getUser(additionalUser.getId());

        if (renamedUser.isPresent()) {
            userService.deleteUser(renamedUser.get().getId());

            log.info("✅ После удаления {}", showUsersInDb());

            userService.getAllUsers().forEach(it -> {
                log.info(it.toString());
            });
        }
    }

    private List<User> showUsersInDb() {
        return userService.getAllUsers();
    }
}
