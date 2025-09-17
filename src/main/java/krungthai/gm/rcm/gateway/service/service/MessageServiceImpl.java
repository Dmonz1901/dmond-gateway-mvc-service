package krungthai.gm.rcm.gateway.service.service;


import krungthai.gm.rcm.gateway.service.redis.model.MessageModel;
import krungthai.gm.rcm.gateway.service.repository.JdbcMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final JdbcMessageRepository jdbcMessageRepository;

    @Override
    public List<MessageModel> findAllMessages() {
        return jdbcMessageRepository.findAllMessages();
    }

    @Override
    public String findMessageByCode(String messageCode) {
        return jdbcMessageRepository.findMessageDescByCode(messageCode);
    }

}
