package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.model.ActivityLog;
import org.springframework.stereotype.Repository;

@Repository
public interface JdbcActivityLogRepository {

    void insertActivityLog(ActivityLog activityLog);

}
