package krungthai.gm.rcm.gateway.service.controller.system;

import krungthai.gm.rcm.gateway.service.redis.service.Oauth2RedisService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/system/oauth2")
@RequiredArgsConstructor
public class Oauth2RedisController {

    private final Oauth2RedisService oauth2RedisService;

    @PostMapping(value = "/clear")
    public void clear() {
        oauth2RedisService.deleteAll();
    }

}
