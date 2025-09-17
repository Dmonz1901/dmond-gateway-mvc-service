package krungthai.gm.rcm.gateway.service.service;

import krungthai.gm.rcm.gateway.service.redis.model.ConstantModel;

import java.util.List;

public interface ConstantService {

    List<ConstantModel> findAllConstant();

}
