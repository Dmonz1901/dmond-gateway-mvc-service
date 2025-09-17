package krungthai.gm.rcm.gateway.service.redis.service;

import krungthai.gm.rcm.gateway.service.redis.model.ConstantModel;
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
public class ConstantRedisServiceImpl implements ConstantRedisService {

    @Value("${spring.data.redis.hash.constant.prefix}")
    private String prefix;

    private final RedisTemplate<String, Object> redisTemplate;

    @Override
    public void saveAll(List<ConstantModel> constantRedis) {
        HashOperations<String, String, String> hashOps = redisTemplate.opsForHash();

        Map<String, String> map = new HashMap<>();
        for (ConstantModel item : constantRedis) {
            map.put(item.getConfigKey(), item.getConfigValue());
        }

        hashOps.putAll(prefix, map);
        redisTemplate.persist(prefix);
    }

    @Override
    public List<ConstantModel> getAllConstant() {
        HashOperations<String, String, String> hashOps = redisTemplate.opsForHash();
        Map<String, String> allEntries = hashOps.entries(prefix);

        return allEntries.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(entry -> new ConstantModel(entry.getKey(), entry.getValue()))
                .toList();
    }

    @Override
    public ConstantModel findConfigValueByConfigKey(String configKey) {
        HashOperations<String, String, String> hashOps = redisTemplate.opsForHash();
        String configValue = hashOps.get(prefix, configKey);

        if (configValue == null) return null;

        return new ConstantModel(configKey, configValue);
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
