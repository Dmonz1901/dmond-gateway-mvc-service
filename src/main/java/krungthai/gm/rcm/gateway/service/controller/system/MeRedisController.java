package krungthai.gm.rcm.gateway.service.controller.system;

import krungthai.gm.rcm.gateway.service.redis.service.MeUserRedisService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/system/me")
@RequiredArgsConstructor
public class MeRedisController {

    private final MeUserRedisService meUserRedisService;

    @PostMapping(value = "/clear")
    public void clear() {
        meUserRedisService.deleteAll();
    }

}
