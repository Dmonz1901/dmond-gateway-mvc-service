package krungthai.gm.rcm.gateway.service.service;


import krungthai.gm.rcm.gateway.service.redis.model.DateModel;
import krungthai.gm.rcm.gateway.service.repository.JdbcDateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DateServiceImpl implements DateService {

    private final JdbcDateRepository jdbcDateRepository;

    @Override
    public List<DateModel> findAllDate() {
        return jdbcDateRepository.findAllDate();
    }

}
