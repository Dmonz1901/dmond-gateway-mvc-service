package krungthai.gm.rcm.gateway.service.service;

import krungthai.gm.rcm.gateway.service.redis.model.ConstantModel;
import krungthai.gm.rcm.gateway.service.repository.JdbcConstantRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ConstantServiceImpl implements ConstantService {

    private final JdbcConstantRepository jdbcConstantRepository;

    @Override
    public List<ConstantModel> findAllConstant() {
        return jdbcConstantRepository.findByActiveTrue();
    }

}

