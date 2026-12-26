package com.example.demo;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Service
@RestController
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/calculate")
    public double calculate(@RequestParam("a") double a, @RequestParam("c") String operation, @RequestParam("b") double b) {
        System.out.println("Calculating " + operation + " of " + a + " and " + b);
        switch (operation) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                if (b == 0) {
                    throw new IllegalArgumentException("Division by zero is not allowed.");
                }
                return a / b;
            default:
                throw new IllegalArgumentException("Invalid operation: " + operation);
        }
    }

    // @GetMapping("/{a}/-/{b}")
    // public int calculateSubtraction(@PathVariable("a") int a, @PathVariable("b") int b){
    //     System.out.println("Calculating subtraction of " + a + " and " + b);
    //     return a - b;
    // }

    // @GetMapping("/{a}/*/{b}")
    // public int calculateMultiplication(@PathVariable("a") int a, @PathVariable("b") int b){
    //     System.out.println("Calculating multiplication of " + a + " and " + b);
    //     return a * b;
    // }

    // @GetMapping("/{a}/div/{b}")
    // public int calculateDivision(@PathVariable("a") int a, @PathVariable("b") int b){
    //     System.out.println("Calculating division of " + a + " and " + b);
    //     return a / b;
    // }

    @GetMapping("/createUser")
    public User createUser(@RequestParam("name") String name, @RequestParam("age") int age, @RequestParam("email") String email) {
        
        User user = new User(name, age, email);
        userRepository.save(user);
        System.out.println("Created user: " + user.getName() + ", Age: " + user.getAge() + ", Email: " + user.getEmail());
        return user;
    }

    @GetMapping("/users/{name}")
    public User getUserByName(@PathVariable("name") String name){
        User user = userRepository.findAll().stream().filter(userEntry -> userEntry.getName().equals(name)).findFirst().orElse(null);
        if (user != null){
            System.out.println("Retrieved user: " + user.getName());
        }
        return user;
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}