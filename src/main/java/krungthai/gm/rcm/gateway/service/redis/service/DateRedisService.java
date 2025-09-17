package krungthai.gm.rcm.gateway.service.redis.service;


import krungthai.gm.rcm.gateway.service.redis.model.DateModel;

import java.util.List;

public interface DateRedisService {

    void saveDateToRedisHash(List<DateModel> dateModelList);

    List<DateModel> getAllDateValues();

    DateModel getDateValByDateName(String dateName);

    void clearByPrefix();
}
