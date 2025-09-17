package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.redis.model.MessageModel;
import krungthai.gm.rcm.gateway.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdbcMessageRepositoryImpl implements JdbcMessageRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<MessageModel> findAllMessages() {
        try {
            String sql = "SELECT message_code, message_desc FROM tb_s_message";
            return jdbcTemplate.query(sql, (rs, rowNum) -> new MessageModel(
                    rs.getString("message_code"),
                    rs.getString("message_desc")
            ));
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            logError(message);
            throw e;
        }
    }

    private static void logError(String message) {
        log.error("JDBC Exception occurred: {}", message);
    }

    @Override
    public String findMessageDescByCode(String messageCode) {
        String sql = "SELECT message_desc FROM tb_s_message WHERE message_code = ?";

        try {
            log.debug("Query message code {} on database", messageCode);
            return jdbcTemplate.queryForObject(sql, String.class, messageCode);
        } catch (EmptyResultDataAccessException e) {
            log.warn("Message code {} not found in database", messageCode);
            return null;
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            logError(message);
            throw e;
        }
    }

}
