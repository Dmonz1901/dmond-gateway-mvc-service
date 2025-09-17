package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.redis.model.DateModel;
import krungthai.gm.rcm.gateway.service.utils.ExceptionUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class JdbcDateRepositoryImpl implements JdbcDateRepository {

    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<DateModel> findAllDate() {
        List<DateModel> dateModelList;
        try {
            String sql = "SELECT date_val, date_name FROM tb_s_date";

            dateModelList = jdbcTemplate.query(sql, (rs, rowNum) -> new DateModel(
                rs.getString("date_name"),
                rs.getString("date_val")
            ));
        } catch (Exception e) {
            String message = ExceptionUtils.buildMessage(e);
            log.error("JDBC Exception occurred: {}", message);
            throw e;
        }
        return dateModelList;
    }

}
