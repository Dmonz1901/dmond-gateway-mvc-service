package krungthai.gm.rcm.gateway.service.business;

import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.redis.model.CustomerDetailsModel;

import java.util.List;

public interface CustomerDetailBusiness {

    void loadCustomerDetailIntoRedis();

    void clearByPrefix();

    List<CustomerDetailsModel> getAll() throws ErrorException;

    CustomerDetailsModel getByCifNo(String cifNo) throws ErrorException;

}
