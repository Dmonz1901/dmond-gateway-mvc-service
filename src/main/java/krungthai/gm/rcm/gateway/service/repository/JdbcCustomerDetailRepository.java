package krungthai.gm.rcm.gateway.service.repository;

import krungthai.gm.rcm.gateway.service.redis.model.CustomerDetailsModel;

import java.util.List;

public interface JdbcCustomerDetailRepository {

    List<CustomerDetailsModel> getAllCustomerDetails();

}
