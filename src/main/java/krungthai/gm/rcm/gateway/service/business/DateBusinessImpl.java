package krungthai.gm.rcm.gateway.service.business;

import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.redis.model.DateModel;
import krungthai.gm.rcm.gateway.service.redis.service.DateRedisService;
import krungthai.gm.rcm.gateway.service.service.DateService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static krungthai.gm.rcm.gateway.service.exception.ErrorCode.EC0000;
import static krungthai.gm.rcm.gateway.service.exception.ErrorCode.EC8010;

@Slf4j
@Service
@RequiredArgsConstructor
public class DateBusinessImpl implements DateBusiness {

    private final DateRedisService dateRedisService;
    private final DateService dateService;

    @Override
    public void loadDateIntoRedis() {
        List<DateModel> dateModelList = dateService.findAllDate();
        try {
            dateRedisService.clearByPrefix();

            log.info("Start Loaded {} date into Redis.", dateModelList.size());
            dateRedisService.saveDateToRedisHash(dateModelList);
            log.debug("End Loaded date.");
        } catch (Exception e) {
            log.error("Cannot Loaded date model into Redis - Cause: {}", e.getMessage());
        }
    }

    @Override
    public void clearByPrefix() {
        dateRedisService.clearByPrefix();
    }

    @Override
    public List<DateModel> getAllDateValues() throws ErrorException {
        List<DateModel> dateModel;
        try {
            dateModel = dateRedisService.getAllDateValues();
        } catch (Exception e) {
            String message = "Redis error while getting date ";
            log.warn("{}: {}", message, e.getMessage());
            throw new ErrorException(ErrorFactory.build(EC0000, message), EC8010);
        }

        return dateModel;
    }

    @Override
    public DateModel getDateValByDateNameForRedis(String dateName) throws ErrorException {
        DateModel dateModel;
        try {
            dateModel = dateRedisService.getDateValByDateName(dateName);
        } catch (Exception e) {
            String message = "Redis error while getting date name " + dateName;
            log.warn("{}: {}", message, e.getMessage());
            throw new ErrorException(ErrorFactory.build(EC0000, message), EC8010);
        }

        return dateModel;
    }

}
