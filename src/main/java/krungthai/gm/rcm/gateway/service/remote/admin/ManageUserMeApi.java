package krungthai.gm.rcm.gateway.service.remote.admin;


import krungthai.gm.rcm.gateway.service.dto.ResponseDTO;
import krungthai.gm.rcm.gateway.service.redis.model.MeUserAccountModel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "ManageUserMeApi", url = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.uri}")
public interface ManageUserMeApi {

    @PostMapping(value = "${app.remote.endpoints.api.gm-rcm-adm-manage-service.paths.user.get-me}")
    ResponseDTO<MeUserAccountModel> user(@RequestHeader("username") String username);

}
