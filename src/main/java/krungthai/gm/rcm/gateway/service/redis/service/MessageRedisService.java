package krungthai.gm.rcm.gateway.service.redis.service;


import krungthai.gm.rcm.gateway.service.redis.model.MessageModel;

import java.util.List;

public interface MessageRedisService {

    void saveMessagesToRedisHash(List<MessageModel> messageModelList);

    List<MessageModel> getAllMessage();

    MessageModel getMessageByCode(String messageCode);

    void clearByPrefix();
}
