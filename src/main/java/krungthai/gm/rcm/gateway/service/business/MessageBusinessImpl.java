package krungthai.gm.rcm.gateway.service.business;

import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.redis.model.MessageModel;
import krungthai.gm.rcm.gateway.service.redis.service.MessageRedisService;
import krungthai.gm.rcm.gateway.service.service.MessageService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static krungthai.gm.rcm.gateway.service.exception.ErrorCode.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageBusinessImpl implements MessageBusiness {

    private final MessageRedisService messageRedisService;
    private final MessageService messageService;

    @Override
    public void loadMessageIntoRedis() {
        List<MessageModel> messageModelList = messageService.findAllMessages();
        try {
            messageRedisService.clearByPrefix();

            log.info("Start Loaded {} messages into Redis.", messageModelList.size());
            messageRedisService.saveMessagesToRedisHash(messageModelList);
            log.debug("End Loaded messages.");
        } catch (Exception e) {
            log.error("Cannot Loaded message model into Redis - Cause: {}", e.getMessage());
        }
    }

    @Override
    public void clearByPrefix() {
        messageRedisService.clearByPrefix();
    }

    @Override
    public List<MessageModel> getAllMessage() throws ErrorException {
        List<MessageModel> messageModelList;
        try {
            messageModelList = messageRedisService.getAllMessage();
        } catch (Exception e) {
            String message = "Redis error while getting message ";
            log.warn("{}: {}", message, e.getMessage());
            throw new ErrorException(ErrorFactory.build(EC0000, message), EC8010);
        }

        return messageModelList;
    }

    @Override
    public MessageModel getMessageDescByCodeForRedis(String messageCode) throws ErrorException {
        MessageModel messageModel;
        try {
            messageModel = messageRedisService.getMessageByCode(messageCode);
        } catch (Exception e) {
            String message = "Redis error while getting message code " + messageCode;
            log.warn("{}: {}", message, e.getMessage());
            throw new ErrorException(ErrorFactory.build(EC0000, message), EC8003);
        }

        return messageModel;
    }

    @Override
    public String getMessageDescByCode(String messageCode) {
        String messageDesc = null;
        try {
            messageDesc = messageRedisService.getMessageByCode(messageCode).getMessageDesc();
        } catch (Exception e) {
            log.warn("Redis error while getting message code {}: {}", messageCode, e.getMessage());
            messageDesc = messageService.findMessageByCode(messageCode);
        }
        if (messageDesc == null) {
            messageDesc = "Message code " + messageCode + " not found.";
            log.warn(messageDesc);
        }
        return messageDesc;
    }
}
