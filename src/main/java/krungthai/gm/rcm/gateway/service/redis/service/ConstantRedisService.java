package krungthai.gm.rcm.gateway.service.redis.service;


import krungthai.gm.rcm.gateway.service.redis.model.ConstantModel;

import java.util.List;

public interface ConstantRedisService {

    void saveAll(List<ConstantModel> constantRedis);

    List<ConstantModel> getAllConstant();

    ConstantModel findConfigValueByConfigKey(String configKey);

    void clearByPrefix();
}
