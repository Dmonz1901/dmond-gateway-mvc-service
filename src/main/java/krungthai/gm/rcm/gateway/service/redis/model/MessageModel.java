package krungthai.gm.rcm.gateway.service.redis.model;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MessageModel {

    private String messageCode;

    private String messageDesc;

}
