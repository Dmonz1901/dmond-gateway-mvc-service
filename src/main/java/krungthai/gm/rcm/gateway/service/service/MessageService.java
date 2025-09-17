package krungthai.gm.rcm.gateway.service.service;

import krungthai.gm.rcm.gateway.service.redis.model.MessageModel;

import java.util.List;

public interface MessageService {

    List<MessageModel> findAllMessages();

    String findMessageByCode(String messageCode);

}
