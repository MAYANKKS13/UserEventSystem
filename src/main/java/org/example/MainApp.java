package org.example;

import org.example.messaging.MessageConsumer;
import org.example.model.User;
import org.example.service.UserService;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();

        User user = new User(name, email);
        UserService service = new UserService();
        service.registerUser(user);
        sc.close();

        System.out.println("---------User creation cycle completed----------");
        MessageConsumer consumer = new MessageConsumer();
        consumer.consumeMessage();
    }
}