package krungthai.gm.rcm.gateway.service.redis.service;

import krungthai.gm.rcm.gateway.service.redis.model.MessageModel;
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
public class MessageRedisServiceImpl implements MessageRedisService {

    private final RedisTemplate<String, Object> redisTemplate;

    @Value("${spring.data.redis.hash.message.prefix}")
    private String prefix;

    @Override
    public void saveMessagesToRedisHash(List<MessageModel> messageModelList) {
        HashOperations<String, String, String> hashOps = redisTemplate.opsForHash();

        Map<String, String> map = new HashMap<>();
        for (MessageModel msg : messageModelList) {
            map.put(msg.getMessageCode(), msg.getMessageDesc());
        }

        hashOps.putAll(prefix, map);
        redisTemplate.persist(prefix);
    }

    @Override
    public List<MessageModel> getAllMessage() {
        HashOperations<String, String, String> hashOps = redisTemplate.opsForHash();
        Map<String, String> allEntries = hashOps.entries(prefix);

        return allEntries.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(entry -> new MessageModel(entry.getKey(), entry.getValue()))
                .toList();
    }

    @Override
    public MessageModel getMessageByCode(String messageCode) {
        HashOperations<String, String, String> hashOps = redisTemplate.opsForHash();
        String messageDesc = hashOps.get(prefix, messageCode);

        if (messageDesc == null) return null;

        return new MessageModel(messageCode, messageDesc);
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

