package krungthai.gm.rcm.gateway.service.redis.service;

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
public class CleanRedisServiceImpl implements CleanRedisService {

    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public void deleteAll() {
        try {
            log.warn("Redis: flush current database");
            redisTemplate.getConnectionFactory().getConnection().flushDb();
            log.info("Redis: All keys deleted from current DB");
        } catch (Exception e) {
            log.error("Redis flush failed. message = {}", e.getMessage(), e);
        }
    }

}

