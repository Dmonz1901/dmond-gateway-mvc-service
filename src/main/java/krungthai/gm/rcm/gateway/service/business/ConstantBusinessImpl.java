package krungthai.gm.rcm.gateway.service.business;

import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.exception.ErrorException;
import krungthai.gm.rcm.gateway.service.redis.model.ConstantModel;
import krungthai.gm.rcm.gateway.service.redis.service.ConstantRedisService;
import krungthai.gm.rcm.gateway.service.service.ConstantService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

import static krungthai.gm.rcm.gateway.service.exception.ErrorCode.*;

@Slf4j
@Service
@RequiredArgsConstructor
public class ConstantBusinessImpl implements ConstantBusiness {

    private final ConstantRedisService constantRedisService;

    private final ConstantService constantService;

    @Override
    public void loadConstantIntoRedis() {
        List<ConstantModel> results = constantService.findAllConstant();
        try {
            constantRedisService.clearByPrefix();

            log.info("Start Loaded {} constant into Redis.", results.size());
            constantRedisService.saveAll(results);
            log.debug("End Loaded constant.");
        } catch (Exception e) {
            log.error("Cannot Loaded constant model into Redis - Cause: {}", e.getMessage());
        }
    }

    @Override
    public void clearByPrefix() {
        constantRedisService.clearByPrefix();
    }

    @Override
    public List<ConstantModel> getAllConstant() throws ErrorException {
        List<ConstantModel> constantModelList;
        try {
            constantModelList = constantRedisService.getAllConstant();
        } catch (Exception e) {
            String message = "Redis error while getting constant ";
            log.warn("{}: {}", message, e.getMessage());
            throw new ErrorException(ErrorFactory.build(EC0000, message), EC8010);
        }

        return constantModelList;
    }

    @Override
    public ConstantModel findConfigValueByConfigKey(String configKey) throws ErrorException {
        ConstantModel constantModel;
        try {
            constantModel = constantRedisService.findConfigValueByConfigKey(configKey);
        } catch (Exception e) {
            String message = "Redis error while getting config key " + configKey;
            log.warn("{}: {}", message, e.getMessage());
            throw new ErrorException(ErrorFactory.build(EC0000, message), EC8003);
        }

        return constantModel;
    }

}
