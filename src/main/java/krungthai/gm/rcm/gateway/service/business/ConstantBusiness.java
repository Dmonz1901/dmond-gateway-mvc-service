package krungthai.gm.rcm.gateway.service.business;

import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.redis.model.ConstantModel;

import java.util.List;

public interface ConstantBusiness {
    void loadConstantIntoRedis();

    void clearByPrefix();

    List<ConstantModel> getAllConstant() throws ErrorException;

    ConstantModel findConfigValueByConfigKey(String configKey) throws ErrorException;

}
