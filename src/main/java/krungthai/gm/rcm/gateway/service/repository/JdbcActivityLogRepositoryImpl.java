package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.model.ActivityLog;
import krungthai.gm.rcm.gateway.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdbcActivityLogRepositoryImpl implements JdbcActivityLogRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public void insertActivityLog(ActivityLog activityLog) {
        if (activityLog == null) {
            log.warn("No activity log to insert. Input is null.");
            return;
        }

        try {
            log.debug("START: Insert data into tb_m_adm_activity_log.");

            String sql = """
                    INSERT INTO tb_m_adm_activity_log (
                        action, request_id, action_by, action_date, client_ip, token_id, descriptions, json_request, json_response, menu
                    ) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """;

            log.debug("SQL = {}", sql);

            jdbcTemplate.update(sql,
                    activityLog.getAction(),
                    activityLog.getRequestId(),
                    activityLog.getActionBy(),
                    activityLog.getActionDate(),
                    activityLog.getClientIp(),
                    activityLog.getTokenId(),
                    activityLog.getDescription(),
                    activityLog.getJsonRequest(),
                    activityLog.getJsonResponse(),
                    activityLog.getMenu()
            );

            log.debug("END: Insert data into tb_m_adm_activity_log.");
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            log.error("JDBC Exception occurred: {}", message);
            throw e;
        }
    }


}
