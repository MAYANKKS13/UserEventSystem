package org.example.controller;

import org.example.model.User;
import org.example.service.UserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public String registerUser(@RequestBody User user) throws Exception {
        userService.registerUser(user);
        return "User registered successfully";
    }

    @GetMapping("/getAllUsers")
    public List<User> getAllUsers() throws Exception {
        return userService.getAllUsers();
    }

    @GetMapping("/getUserByEmail/{email}")
    public User getUser(@PathVariable String email) throws Exception {
        return userService.getUser(email);
    }

    @DeleteMapping("/deleteUserByEmail/{email}")
    public String deleteUser(@PathVariable String email) throws Exception {
        try {
            boolean isDeleted = userService.deleteUser(email);
            if (!isDeleted) {
                return "User not found with email: " + email;
            }
            return "User " + email + " deleted successfully";
        }
        catch (Exception e){
            return "An error occurred while trying to delete user with email: " + email;
        }
    }



}
