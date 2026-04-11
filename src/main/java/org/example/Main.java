package org.example;

import org.example.domain.User;
import org.example.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import java.util.List;

@ComponentScan
public class Main {
    public static void main(String[] args) {
        var context = new AnnotationConfigApplicationContext(Main.class);
        var userService = context.getBean(UserService.class);

        userService.registerUser("1user1");

        List<User> users = userService.getAllUsers();
        users.forEach(System.out::println);

        if (!users.isEmpty()) {
            User firstUser = users.get(0);
            userService.renameUser(firstUser.getId(), "2user2");

            System.out.println("✅ После переименования:");

            userService.getAllUsers().forEach(System.out::println);
        }

        if (!users.isEmpty()) {
            User firstUser = users.get(0);
            userService.deleteUser(firstUser.getId());

            System.out.println("✅ После удаления:");

            userService.getAllUsers().forEach(System.out::println);
        }
    }
}