package org.example;

import org.example.model.User;
import org.example.service.UserService;

public class MainApp {
    public static void main(String[] args) throws Exception {

        User user = new User("Mayank", "mayank.@email.com");
        UserService service = new UserService();
        service.registerUser(user);

        System.out.println("---------User creation cycle completed----------");
    }
}