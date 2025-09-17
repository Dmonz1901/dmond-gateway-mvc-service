package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.redis.model.ConstantModel;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JdbcConstantRepository {

    List<ConstantModel> findByActiveTrue();

}
