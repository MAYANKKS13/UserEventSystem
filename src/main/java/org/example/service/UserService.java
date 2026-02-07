package org.example.service;

import org.example.cache.UserCache;
import org.example.database.UserDatabase;
import org.example.messaging.MessageProducer;
import org.example.model.User;

public class UserService {

    private UserDatabase userDb = new UserDatabase();
    private UserCache userCache = new UserCache();
    private MessageProducer userMessage = new MessageProducer();

    public void registerUser(User user) throws Exception {
        User cachedUser = userCache.getUserFromCache(user.getEmail());
        if (cachedUser != null) {
            System.out.println("----------Registration Cancelled.-----------");
            System.out.println("User already exists in cache with email: "+user.getEmail());
            return;
        }
        User dbUser = userDb.getUserByDb(user.getEmail());
        if (dbUser != null) {
            System.out.println("----------Registration Cancelled.-----------");
            System.out.println("User already exists in db with email: "+user.getEmail());
            userCache.cacheUser(dbUser);
            return;
        }
        userDb.saveUser(user);
        userCache.cacheUser(user);
        userMessage.sendMessage("New user registered: " + user.getName() + ", Email: " + user.getEmail());

        System.out.println("User registration completed for: " + user.getName());
    }

    public User getUser(String email) throws Exception {
        long startTime = System.nanoTime();
        User cachedUser = userCache.getUserFromCache(email);
        if (cachedUser != null) {
            System.out.println("User fetched in cache for email: " + email);
            long endTime = System.nanoTime();
            System.out.println("Time taken from Redis: " + (endTime - startTime) + " nanoseconds");
            return cachedUser;
        }
        User dbUser = userDb.getUserByDb(email);
        if (dbUser != null) {
            System.out.println("User fetched in db for email: " + email);
            long endTime = System.nanoTime();
            System.out.println("Time taken from Db: " + (endTime - startTime) + " nanoseconds");
            userCache.cacheUser(dbUser);
        }
        return dbUser;
    }
}
