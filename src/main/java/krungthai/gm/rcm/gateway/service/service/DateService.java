package krungthai.gm.rcm.gateway.service.service;

import krungthai.gm.rcm.gateway.service.redis.model.DateModel;

import java.util.List;

public interface DateService {

    List<DateModel> findAllDate();

}
