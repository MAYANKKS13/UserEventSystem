package org.example.cache;

import org.example.model.User;
import org.springframework.stereotype.Component;
import redis.clients.jedis.Jedis;

@Component
public class UserCache {
    public void cacheUser(User user) {
        Jedis jedis = new Jedis("localhost", 6379);
        String key = "user:" + user.getEmail();

        jedis.hset(key, "name", user.getName());
        jedis.hset(key, "email", user.getEmail());
        jedis.close();
    }

    public User getUserFromCache(String email) {
        Jedis jedis = new Jedis("localhost", 6379);
        String key = "user:" + email;
        if(!jedis.exists(key)) {
            jedis.close();
            return null;
        }
        String name = jedis.hget(key, "name");
        String mail = jedis.hget(key, "email");
        jedis.close();
        return new User(name, mail);
    }

    public void deleteUserFromCache(String email) {
        Jedis jedis = new Jedis("localhost", 6379);
        String key = "user:" + email;
        jedis.del(key);
        jedis.close();
    }
}
