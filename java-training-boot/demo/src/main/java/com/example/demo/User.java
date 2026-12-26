package com.example.demo;
import jakarta.validation.constraints.NotNull;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import java.util.List;
import java.util.ArrayList;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@Table(name = "users")
public class User {

    private static List<User> users = new ArrayList<>();

    static {
        users.add(new User("Alice", 19, "alice@example.com"));
        users.add(new User("Bob", 25, "bob@example.com"));
        users.add(new User("Charlie", 30, "charlie@example.com"));
    }

    @Valid
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;

    @Valid
    @NotNull
    public String name;
    @Valid
    @NotNull
    public int age;
    @Valid
    @Email
    public String email;

    public static List<User> getUsers() {
        return users;
    }

    public static void addUser(User user) {
        users.add(user);
    }

    public static List<User> getAllUsers(){
        return users;
    }

    public static User getUserByName(String name){
        for (User user : users){
            if (user.getName().equals(name)){
                return user;
            }
        }
        return null;
    }

    public User(String name, int age, String email){
        this.name = name;
        this.age = age;
        this.email = email;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getEmail(){
        return email;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setAge(int age){
        this.age = age;
    }

    public void setEmail(String email){
        this.email = email;
    }
}
