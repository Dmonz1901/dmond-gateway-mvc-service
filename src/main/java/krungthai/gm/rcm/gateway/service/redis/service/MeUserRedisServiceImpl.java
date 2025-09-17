package krungthai.gm.rcm.gateway.service.redis.service;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import krungthai.gm.rcm.gateway.service.redis.model.CustomerDetailsModel;
import krungthai.gm.rcm.gateway.service.redis.model.MeUserAccountModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
@RequiredArgsConstructor
public class MeUserRedisServiceImpl implements MeUserRedisService {

    private final RedisTemplate<String, Object> redisTemplate;

    @Value("${spring.data.redis.hash.me-user-account.prefix}")
    private String prefix;

    @Value("${spring.data.redis.hash.me-user-account.ttl}")
    private long ttl;

    @Override
    public MeUserAccountModel findByUsername(String username) {
        String key = prefix + username;
        log.debug("Redis: find me user account by key {}", key);
        Object value = redisTemplate.opsForValue().get(key);

        if (value == null) return null;

        ObjectMapper mapper = new ObjectMapper();
        mapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        return mapper.convertValue(value, MeUserAccountModel.class);
    }

    @Async
    @Override
    public void save(MeUserAccountModel meUserAccountModel) {
        String key = prefix + meUserAccountModel.getUsername();
        log.debug("Redis: save me user account {}", meUserAccountModel);
        redisTemplate.opsForValue().set(key, meUserAccountModel, ttl, TimeUnit.SECONDS);
    }

    @Async
    @Override
    public void deleteAllByUsername(String username) {
        String key = prefix + username;
        log.debug("Redis: delete me user account by key {}", key);
        redisTemplate.delete(key);
    }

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

