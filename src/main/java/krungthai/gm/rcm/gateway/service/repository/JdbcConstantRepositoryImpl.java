package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.redis.model.ConstantModel;
import krungthai.gm.rcm.gateway.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdbcConstantRepositoryImpl implements JdbcConstantRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<ConstantModel> findByActiveTrue() {
        List<ConstantModel> constantModelList;
        try {
            String sql = "SELECT config_key, config_value FROM tb_c_constant WHERE active_flag = 1";

            constantModelList = jdbcTemplate.query(sql, (rs, rowNum) -> new ConstantModel(
                    rs.getString("config_key"),
                    rs.getString("config_value")
            ));
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            log.error("JDBC Exception occurred: {}", message);
            throw e;
        }
        return constantModelList;
    }

}
