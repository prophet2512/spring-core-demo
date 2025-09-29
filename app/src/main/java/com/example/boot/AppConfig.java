package com.example.boot;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.atomic.AtomicBoolean;

@Configuration
public class AppConfig {

    @Bean
    public VoucherRepositoryBoot voucherRepositoryBoot() {
        return new VoucherRepositoryBoot();
    }

    @Bean
    public VoucherServiceBoot voucherServiceBoot() {
        return new VoucherServiceBoot(voucherRepositoryBoot());
    }

    @Bean
    public ConcurrentRedeemService concurrentRedeemService() {
        return new ConcurrentRedeemService();
    }

    @Bean
    public RedeemServiceAtomic redeemServiceAtomic() {
        return new RedeemServiceAtomic();
    }

}
