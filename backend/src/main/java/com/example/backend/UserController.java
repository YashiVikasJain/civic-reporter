package com.example.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/hello")
    public String hello() {
        User user = new User("Alice", "alice@example.com", "pass123");
        userRepository.save(user);
        return "Hello World! User saved with ID: " + user.getId();
    }
}
