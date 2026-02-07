package org.example;

import org.example.messaging.MessageConsumer;
import org.example.model.User;
import org.example.service.UserService;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        UserService service = new UserService();

        System.out.println("1. Register User");
        System.out.println("2. Get User by Email");
        System.out.print("Choose option (1/2): ");
        int option = sc.nextInt();
        sc.nextLine();
        if(option == 1) {
            System.out.print("Enter name: ");
            String name = sc.nextLine();
            System.out.print("Enter email: ");
            String email = sc.nextLine();
            User user = new User(name, email);
            service.registerUser(user);
            System.out.println("---------User creation cycle completed----------");
        }
        else if (option == 2) {
            System.out.print("Enter email: ");
            String email = sc.nextLine();
            User user = service.getUser(email);
            if(user != null) {
                System.out.println("User found: Name: " + user.getName() + ", Email: " + user.getEmail());
            } else {
                System.out.println("User not found with email: " + email);
            }
        }
        else {
            System.out.println("Invalid option selected.");
        }
        sc.close();

        MessageConsumer consumer = new MessageConsumer();
        consumer.consumeMessage();
    }
}