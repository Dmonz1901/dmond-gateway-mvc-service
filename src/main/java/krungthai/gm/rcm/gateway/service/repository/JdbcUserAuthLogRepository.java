package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.model.UserAuthLog;
import org.springframework.stereotype.Repository;

@Repository
public interface JdbcUserAuthLogRepository {

    void save(UserAuthLog userAuthLog);

    UserAuthLog findByTokenId(String tokenId);

}