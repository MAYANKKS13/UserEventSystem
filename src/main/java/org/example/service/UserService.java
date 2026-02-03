package org.example.service;

import org.example.cache.UserCache;
import org.example.db.UserRepository;
import org.example.messaging.MessageProducer;
import org.example.model.User;

public class UserService {

    private UserRepository userRepo = new UserRepository();
    private UserCache userCache = new UserCache();
    private MessageProducer userMessage = new MessageProducer();

    public void registerUser(User user) throws Exception {
        userRepo.saveUser(user);
        userCache.cacheUser(user);
        userMessage.sendMessage("New user registered: " + user.getName() + ", Email: " + user.getEmail());

        System.out.println("User registration completed for: " + user.getName());
    }
}
