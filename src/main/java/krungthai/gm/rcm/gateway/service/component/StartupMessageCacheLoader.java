package krungthai.gm.rcm.gateway.service.component;

import krungthai.gm.rcm.gateway.service.business.ConstantBusiness;
import krungthai.gm.rcm.gateway.service.business.CustomerDetailBusiness;
import krungthai.gm.rcm.gateway.service.business.DateBusiness;
import krungthai.gm.rcm.gateway.service.business.MessageBusiness;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;

@Slf4j
@Component
@RequiredArgsConstructor
public class StartupMessageCacheLoader {

    private final DateBusiness dateBusiness;

    private final MessageBusiness messageBusiness;

    private final ConstantBusiness constantBusiness;

    private final CustomerDetailBusiness customerDetailBusiness;

    @EventListener(ApplicationReadyEvent.class)
    public void loadMessagesToRedis() {
        log.info("Starting to load cache into Redis...");

        CompletableFuture<Void> dateFuture = CompletableFuture.runAsync(dateBusiness::loadDateIntoRedis);
        CompletableFuture<Void> messageFuture = CompletableFuture.runAsync(messageBusiness::loadMessageIntoRedis);
        CompletableFuture<Void> constantFuture = CompletableFuture.runAsync(constantBusiness::loadConstantIntoRedis);
        CompletableFuture<Void> customerDetailFuture = CompletableFuture.runAsync(customerDetailBusiness::loadCustomerDetailIntoRedis);

        CompletableFuture.allOf(dateFuture, messageFuture, constantFuture, customerDetailFuture).join();

        log.info("Finished loading cache into Redis.");
    }

}
