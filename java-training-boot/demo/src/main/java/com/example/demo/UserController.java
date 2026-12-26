package com.example.demo;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    public double calculate(double a, String operation, double b){
        return userService.calculate(a, operation, b);
    }

    public User createUser(String name, int age, String email){
        return userService.createUser(name, age, email);
    }
}
