package krungthai.gm.rcm.gateway.service.business;

import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.redis.model.DateModel;

import java.util.List;

public interface DateBusiness {

    void loadDateIntoRedis();

    void clearByPrefix();

    List<DateModel> getAllDateValues() throws ErrorException;

    DateModel getDateValByDateNameForRedis(String dateName) throws ErrorException;

}
