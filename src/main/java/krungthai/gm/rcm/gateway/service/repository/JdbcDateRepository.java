package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.redis.model.DateModel;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JdbcDateRepository {

    List<DateModel> findAllDate();

}
