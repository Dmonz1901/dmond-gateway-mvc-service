package krungthai.gm.rcm.gateway.service.business;

import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.redis.model.MessageModel;

import java.util.List;

public interface MessageBusiness {

    void loadMessageIntoRedis();

    void clearByPrefix();

    List<MessageModel> getAllMessage() throws ErrorException;

    MessageModel getMessageDescByCodeForRedis(String messageCode) throws ErrorException;

    String getMessageDescByCode(String messageCode);

}
