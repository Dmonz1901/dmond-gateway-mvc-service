package krungthai.gm.rcm.gateway.service.redis.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class Oauth2RedisServiceImpl implements Oauth2RedisService {

    private final RedisTemplate<String, Object> redisTemplate;

    @Value("${spring.data.redis.hash.oauth2.prefix}")
    private String prefix;

    @Override
    public void deleteAll() {
        try {
            log.warn("Redis: delete all keys with prefix {}", prefix);

            Set<String> keys = redisTemplate.keys(prefix + "*");
            if (keys != null && !keys.isEmpty()) {
                redisTemplate.delete(keys);
                log.info("Deleted {} keys with prefix {}", keys.size(), prefix);
            } else {
                log.info("No keys found with prefix {}", prefix);
            }
        } catch (Exception e) {
            log.error("Redis delete all keys with prefix {} failed message = {}", prefix, e.getMessage());
        }
    }
}
