package krungthai.gm.rcm.gateway.service.service;

import krungthai.gm.rcm.gateway.service.redis.model.CustomerDetailsModel;

import java.util.List;

public interface CustomerDetailService {

    List<CustomerDetailsModel> getAllCustomerDetails();

}
