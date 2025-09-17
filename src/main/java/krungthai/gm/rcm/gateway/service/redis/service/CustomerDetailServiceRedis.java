package krungthai.gm.rcm.gateway.service.redis.service;

import krungthai.gm.rcm.gateway.service.redis.model.CustomerDetailsModel;

import java.util.List;

public interface CustomerDetailServiceRedis {

    void saveAll(List<CustomerDetailsModel> customerDetailsRedis);

    CustomerDetailsModel getByCifNo(String cifNo);

    List<CustomerDetailsModel> getAll();

    void clearByPrefix();
}
