package org.example.service;

import org.example.cache.UserCache;
import org.example.database.UserDatabase;
import org.example.messaging.MessageProducer;
import org.example.model.User;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {
    private final UserDatabase userDb;
    private final UserCache userCache;
    private final MessageProducer userMessage;

    public UserService(UserDatabase userDb, UserCache userCache, MessageProducer userMessage) {
        this.userDb = userDb;
        this.userCache = userCache;
        this.userMessage = userMessage;
    }

    public void registerUser(User user) throws Exception {
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }
        if (user.getName() == null || user.getName().isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or empty");
        }
        User cachedUser = userCache.getUserFromCache(user.getEmail());
        if (cachedUser != null) {
            System.out.println("----------Registration Cancelled.-----------");
            System.out.println("User already exists with this email.");
            return;
        }
        User dbUser = userDb.getUserFromDb(user.getEmail());
        if (dbUser != null) {
            System.out.println("----------Registration Cancelled.-----------");
            System.out.println("User already exists with this email.");
            userCache.cacheUser(dbUser);
            return;
        }
        userDb.saveUser(user);
        userCache.cacheUser(user);
        userMessage.sendMessage("Message from KAFKA, New user registered: " + user.getName() + ", Email: " + user.getEmail());

        System.out.println("User registration completed for: " + user.getName());
    }

    public User getUser(String email) throws Exception {
        long startTime = System.nanoTime();
        User cachedUser = userCache.getUserFromCache(email);
        if (cachedUser != null) {
            System.out.println("User found with this email.");
            long endTime = System.nanoTime();
            System.out.println("Time taken from Redis: " + (endTime - startTime) + " nanoseconds");
            return cachedUser;
        }
        User dbUser = userDb.getUserFromDb(email);
        if (dbUser != null) {
            System.out.println("User found this with email.");
            long endTime = System.nanoTime();
            System.out.println("Time taken from Db: " + (endTime - startTime) + " nanoseconds");
            userCache.cacheUser(dbUser);
        }
        return dbUser;
    }

    public List<User> getAllUsers() throws Exception {
        return userDb.getAllUsers();
    }

    public boolean deleteUser(String email) throws Exception {
        int rowsDeleted = userDb.deleteUserFromDB(email);
        if (rowsDeleted > 0) {
            userCache.deleteUserFromCache(email);
            userMessage.sendMessage("Message from KAFKA, User deleted with email: " + email);
            return true;
        }
        return false;
    }
}
