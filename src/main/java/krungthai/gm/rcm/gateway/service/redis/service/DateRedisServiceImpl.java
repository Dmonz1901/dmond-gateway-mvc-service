package krungthai.gm.rcm.gateway.service.redis.service;

import krungthai.gm.rcm.gateway.service.redis.model.DateModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class DateRedisServiceImpl implements DateRedisService {

    private final RedisTemplate<String, Object> redisTemplate;

    @Value("${spring.data.redis.hash.change-date.prefix}")
    private String prefix;

    @Override
    public void saveDateToRedisHash(List<DateModel> dateModelList) {
        HashOperations<String, String, String> hashOps = redisTemplate.opsForHash();

        Map<String, String> map = new HashMap<>();
        for (DateModel dateModel : dateModelList) {
            map.put(dateModel.getDateName(), dateModel.getDateVal());
        }

        hashOps.putAll(prefix, map);
        redisTemplate.persist(prefix);
    }

    @Override
    public List<DateModel> getAllDateValues() {
        HashOperations<String, String, String> hashOps = redisTemplate.opsForHash();
        Map<String, String> allEntries = hashOps.entries(prefix);

        return allEntries.entrySet().stream()
                .map(entry -> new DateModel(entry.getKey(), entry.getValue()))
                .toList();
    }

    @Override
    public DateModel getDateValByDateName(String dateName) {
        HashOperations<String, String, String> hashOps = redisTemplate.opsForHash();
        String dateVal = hashOps.get(prefix, dateName);

        if (dateVal == null) return null;

        return new DateModel(dateName, dateVal);
    }

    @Override
    public void clearByPrefix() {
        Set<String> keys = redisTemplate.keys(prefix + "*");
        if (keys != null && !keys.isEmpty()) {
            redisTemplate.delete(keys);
            log.info("Deleted Redis keys with prefix: {}", prefix);
        } else {
            log.info("No Redis keys found with prefix: {}", prefix);
        }
    }

}

