package krungthai.gm.rcm.gateway.service.business;

import krungthai.gm.rcm.gateway.service.redis.model.MeUserAccountModel;

public interface UserAccountBusiness {

    void userMeProcess(String username, String bearer, String requestId);

    MeUserAccountModel findByUsername(String username);

}
