package krungthai.gm.rcm.gateway.service.redis.service;

import krungthai.gm.rcm.gateway.service.redis.model.MeUserAccountModel;

public interface MeUserRedisService {

    MeUserAccountModel findByUsername(String username);

    void save(MeUserAccountModel meUserAccountModel);

    void deleteAllByUsername(String username);

    void deleteAll();
}
