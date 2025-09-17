package krungthai.gm.rcm.gateway.service.redis.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;

@Getter
@Setter
@Builder
@RedisHash
@AllArgsConstructor
@NoArgsConstructor
public class ConstantModel {
    @Id
    private String configKey;

    private String configValue;
}
