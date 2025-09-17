package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.redis.model.MessageModel;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JdbcMessageRepository {

    List<MessageModel> findAllMessages();

    String findMessageDescByCode(String messageCode);
}
