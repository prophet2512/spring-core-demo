package com.example.boot;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DemoApplication {
    public static void main(String[] args) throws Exception{
        try(var ctx = new AnnotationConfigApplicationContext()){
            ctx.scan("com.example.boot");

            // Actually performs the refresh
            ctx.refresh();

            VoucherServiceBoot voucherServiceBoot = ctx.getBean(VoucherServiceBoot.class);
            ConcurrentRedeemService concurrentRedeemService = ctx.getBean(ConcurrentRedeemService.class);
            RedeemServiceAtomic redeemServiceAtomic = ctx.getBean(RedeemServiceAtomic.class);

            voucherServiceBoot.createVoucher("v1", 100);
            System.out.println("Fetched "+ voucherServiceBoot.getVoucher("v1"));

            System.out.println("\n--- Running atomic redeem demo (pure Spring) ---");
            concurrentRedeemService.simulateSafe();
            redeemServiceAtomic.atomicRedeem();
        }
    }
}
