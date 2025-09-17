package krungthai.gm.rcm.gateway.service.service;

import krungthai.gm.rcm.gateway.service.redis.model.CustomerDetailsModel;
import krungthai.gm.rcm.gateway.service.repository.JdbcCustomerDetailRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerDetailServiceImpl implements CustomerDetailService {

    private final JdbcCustomerDetailRepository jdbcCustomerDetailRepository;

    @Override
    public List<CustomerDetailsModel> getAllCustomerDetails() {
        return jdbcCustomerDetailRepository.getAllCustomerDetails();
    }

}
