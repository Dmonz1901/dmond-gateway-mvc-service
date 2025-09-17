package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.model.UserAuthLog;
import krungthai.gm.rcm.gateway.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdbcUserAuthLogRepositoryImpl implements JdbcUserAuthLogRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public void save(UserAuthLog userAuthLog) {
        if (userAuthLog == null) {
            log.warn("No user authen log to insert. Input is null.");
            return;
        }

        try {
            log.debug("START: Insert data into tb_t_adm_user_authen_log.");

            String sql = """
                        INSERT INTO tb_t_adm_user_authen_log (
                            id, client_device, client_ip, created_date, login_time, logout_time, remark,
                            remote_addr, remote_host, remote_port, token_id, request_id,
                            user_agent, user_id
                        ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                        ON DUPLICATE KEY UPDATE
                            client_device = VALUES(client_device),
                            client_ip = VALUES(client_ip),
                            created_date = VALUES(created_date),
                            login_time = VALUES(login_time),
                            logout_time = VALUES(logout_time),
                            remark = VALUES(remark),
                            remote_addr = VALUES(remote_addr),
                            remote_host = VALUES(remote_host),
                            remote_port = VALUES(remote_port),
                            token_id = VALUES(token_id),
                            request_id = VALUES(request_id),
                            user_agent = VALUES(user_agent),
                            user_id = VALUES(user_id)
                    """;

            jdbcTemplate.update(sql, userAuthLog.getId(), // ส่ง id มาด้วย
                    userAuthLog.getClientDevice(),
                    userAuthLog.getClientIp(),
                    userAuthLog.getCreatedDate(),
                    userAuthLog.getLoginTime(),
                    userAuthLog.getLogoutTime(),
                    userAuthLog.getRemark(),
                    userAuthLog.getRemoteAddr(),
                    userAuthLog.getRemoteHost(),
                    userAuthLog.getRemotePort(),
                    userAuthLog.getTokenId(),
                    userAuthLog.getRequestId(),
                    userAuthLog.getUserAgent(),
                    userAuthLog.getUserId()
            );

            log.debug("END: Insert data into tb_t_adm_user_authen_log.");
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            logError(message);
            throw e;
        }
    }

    @Override
    public UserAuthLog findByTokenId(String tokenId) {
        try {
            log.debug("START: Find user authen log by token_id = {}", tokenId);

            String sql = """
                        SELECT id,
                               user_id,
                               token_id,
                               request_id,
                               client_device,
                               client_ip,
                               remote_addr,
                               remote_host,
                               remote_port,
                               user_agent,
                               created_date,
                               login_time,
                               logout_time,
                               remark
                          FROM tb_t_adm_user_authen_log
                         WHERE token_id = ?
                    """;

            log.debug("SQL = {}", sql);
            UserAuthLog logResult = jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(UserAuthLog.class), tokenId);

            log.debug("END: Found user authen log by token_id.");
            return logResult;
        } catch (EmptyResultDataAccessException e) {
            log.warn("No record found for token_id = {}", tokenId);
            return null;
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            logError(message);
            throw e;
        }
    }

    private static void logError(String message) {
        log.error("JDBC Exception occurred: {}", message);
    }


}
