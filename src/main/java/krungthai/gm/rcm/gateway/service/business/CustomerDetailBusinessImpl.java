package krungthai.gm.rcm.gateway.service.business;

import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.redis.model.CustomerDetailsModel;
import krungthai.gm.rcm.gateway.service.redis.service.CustomerDetailServiceRedis;
import krungthai.gm.rcm.gateway.service.service.CustomerDetailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static krungthai.gm.rcm.gateway.service.exception.ErrorCode.EC0000;
import static krungthai.gm.rcm.gateway.service.exception.ErrorCode.EC8010;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustomerDetailBusinessImpl implements CustomerDetailBusiness {

    private final CustomerDetailServiceRedis customerDetailServiceRedis;
    private final CustomerDetailService customerDetailService;

    @Override
    public void loadCustomerDetailIntoRedis() {
        List<CustomerDetailsModel> customerDetailsRedis = customerDetailService.getAllCustomerDetails();
        try {
            customerDetailServiceRedis.clearByPrefix();

            log.info("Start Loaded {} customer detail into Redis.", customerDetailsRedis.size());
            customerDetailServiceRedis.saveAll(customerDetailsRedis);
            log.info("End Loaded customer detail.");
        } catch (Exception e) {
            log.error("Cannot Loaded customer detail model into Redis - Cause: {}", e.getMessage());
        }
    }

    @Override
    public void clearByPrefix() {
        customerDetailServiceRedis.clearByPrefix();
    }

    @Override
    public List<CustomerDetailsModel> getAll() throws ErrorException {
        List<CustomerDetailsModel> customerDetailsModelList;
        try {
            customerDetailsModelList = customerDetailServiceRedis.getAll();
        } catch (Exception e) {
            String message = "Redis error while getting customer detail ";
            log.warn("{}: {}", message, e.getMessage());
            throw new ErrorException(ErrorFactory.build(EC0000, message), EC8010);
        }

        return customerDetailsModelList;
    }

    @Override
    public CustomerDetailsModel getByCifNo(String cifNo) throws ErrorException {
        CustomerDetailsModel customerDetailsModel;
        try {
            customerDetailsModel = customerDetailServiceRedis.getByCifNo(cifNo);
        } catch (Exception e) {
            String message = "Redis error while getting cifNo " + cifNo;
            log.warn("{}: {}", message, e.getMessage());
            throw new ErrorException(ErrorFactory.build(EC0000, message), EC8010);
        }

        return customerDetailsModel;
    }

}
