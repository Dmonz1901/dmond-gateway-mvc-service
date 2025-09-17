package krungthai.gm.rcm.gateway.service.business;


import krungthai.gm.rcm.gateway.service.component.ErrorFactory;
import krungthai.gm.rcm.gateway.service.dto.ResponseDTO;
import krungthai.gm.rcm.gateway.service.redis.model.MeUserAccountModel;
import krungthai.gm.rcm.gateway.service.redis.service.MeUserRedisService;
import krungthai.gm.rcm.gateway.service.remote.admin.ManageUserMeApi;
import krungthai.gm.rcm.gateway.service.service.UserAuthLogService;
import krungthai.gm.rcm.gateway.service.utils.JwtUtils;
import krungthai.gm.rcm.gateway.service.utils.ObjectMapperUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import static krungthai.gm.rcm.gateway.service.exception.ErrorCode.EC0008;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserAccountBusinessImpl implements UserAccountBusiness {

    private final MeUserRedisService meUserRedisService;
    private final UserAuthLogService userAuthLogService;
    private final ManageUserMeApi manageUserMeApi;

    @Override
    public void userMeProcess(String username, String bearer, String requestId) {
        log.debug("Process user me for username {}", username);

        try {
            CompletableFuture<ResponseDTO<MeUserAccountModel>> userApiFuture =
                    CompletableFuture.supplyAsync(() -> manageUserMeApi.user(username));

            CompletableFuture<Void> resetUserFuture = CompletableFuture.runAsync(() -> resetUserMe(username, requestId));

            CompletableFuture.allOf(userApiFuture, resetUserFuture).join();

            ResponseDTO<MeUserAccountModel> meUserAccountModel = userApiFuture.get();

            if (meUserAccountModel != null && meUserAccountModel.getData() != null) {
                meUserAccountModel.getData().setJti(JwtUtils.getJti(bearer));

                meUserRedisService.save(meUserAccountModel.getData());

                log.debug("Saved user me to redis: {}", ObjectMapperUtils.writeValueAsString(meUserAccountModel.getData()));
            } else {
                log.warn("User API returned null or empty data for username {}", username);
                throw new AuthenticationException(ErrorFactory.build(EC0008, username).getDesc()) {
                };
            }
        } catch (AuthenticationException e) {
            throw e;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Interrupted while processing user me", e);
        } catch (ExecutionException e) {
            throw new RuntimeException("Execution exception during async processing", e);
        } catch (Exception e) {
            log.error("Failed to process user me for username {}: {}", username, e.getMessage(), e);
        }
    }

    private void resetUserMe(String username, String requestId) {
        MeUserAccountModel byUsername = findByUsername(username);
        if (byUsername != null) {
            String jti = byUsername.getJti();
            if (jti != null) {
                log.debug("Removing user me from redis and logging logout for jti {}", jti);
                meUserRedisService.deleteAllByUsername(username);
                userAuthLogService.saveUserAuthLogout(jti, "Token Expired", requestId);
            }
        }
    }

    @Override
    public MeUserAccountModel findByUsername(String username) {
        MeUserAccountModel meUserAccountModel = null;
        try {
            meUserAccountModel = meUserRedisService.findByUsername(username);
        } catch (Exception e) {
            log.warn("Failed to get user me from Redis for username {}: {}", username, e.getMessage());
        }

        if (meUserAccountModel == null) {
            try {
                log.info("Get user me from API");
                ResponseDTO<MeUserAccountModel> response = manageUserMeApi.user(username);
                meUserAccountModel = response != null ? response.getData() : null;
            } catch (Exception e) {
                log.warn("Failed to get user me from API for username {}: {}", username, e.getMessage());
            }
        }
        return meUserAccountModel;
    }
}
