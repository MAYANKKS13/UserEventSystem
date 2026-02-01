package org.example.cache;

import org.example.model.User;
import redis.clients.jedis.Jedis;

public class RedisCache {
    public void cacheUser(User user) {
        Jedis jedis = new Jedis("localhost", 6379);
        String key = "user:" + user.getId();

        jedis.hset(key, "name", user.getName());
        jedis.hset(key, "email", user.getEmail());
        
        jedis.close();

    }
}
