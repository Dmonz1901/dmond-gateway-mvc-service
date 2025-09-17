package krungthai.gm.rcm.gateway.service.redis.service;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import krungthai.gm.rcm.gateway.service.redis.model.CustomerDetailsModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerDetailServiceRedisImpl implements CustomerDetailServiceRedis {

    private final RedisTemplate<String, Object> redisTemplate;

    @Value("${spring.data.redis.hash.customer-details.prefix}")
    private String prefix;

    @Override
    public void saveAll(List<CustomerDetailsModel> customerDetailsRedis) {
        try {
            log.debug("Redis: save customer details {}", customerDetailsRedis);
            customerDetailsRedis.forEach(detail -> {
                String key = prefix + detail.getCifNo();
                redisTemplate.opsForValue().set(key, detail);
            });
        } catch (Exception e) {
            log.error("Redis save all failed message = {}", e.getMessage());
        }
    }

    @Override
    public CustomerDetailsModel getByCifNo(String cifNo) {
        String key = prefix + cifNo;
        Object value = redisTemplate.opsForValue().get(key);

        if (value == null) return null;

        ObjectMapper mapper = new ObjectMapper();
        mapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        return mapper.convertValue(value, CustomerDetailsModel.class);
    }

    @Override
    public List<CustomerDetailsModel> getAll() {
        Set<String> keys = redisTemplate.keys(prefix + "*");
        if (keys == null || keys.isEmpty()) {
            return Collections.emptyList();
        }

        List<Object> values = redisTemplate.opsForValue().multiGet(keys);
        if (values == null || values.isEmpty()) {
            return Collections.emptyList();
        }

        ObjectMapper mapper = new ObjectMapper();
        mapper.setVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.ANY);
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

        return values.stream()
                .filter(Objects::nonNull)
                .map(val -> mapper.convertValue(val, CustomerDetailsModel.class))
                .toList();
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
