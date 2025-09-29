package com.example.boot;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import org.springframework.core.io.ClassPathResource;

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


    /**
     * Must be static when declared in @Configuration so it gets created early.
     * This loads classpath:application.properties so @Value("${...}") works.
     */
    /*@Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        PropertySourcesPlaceholderConfigurer pspc = new PropertySourcesPlaceholderConfigurer();
        pspc.setLocation(new ClassPathResource("application.properties"));
        return pspc;
    }*/

}
