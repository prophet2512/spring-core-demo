package com.example.boot;

import com.example.boot.counter.CounterBean;
import com.example.boot.counter.PrototypeCounterBean;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.support.ResourcePropertySource;

public class DemoApplication {
    public static void main(String[] args) throws Exception{
        /*try(var ctx = new AnnotationConfigApplicationContext()){
            ctx.scan("com.example.boot");

            // Actually performs the refresh
            ctx.refresh();*/
        try (var ctx = new AnnotationConfigApplicationContext()){

            ctx.scan("com.example.boot");
            ConfigurableEnvironment env = ctx.getEnvironment();
            env.getPropertySources().addLast(
                    new ResourcePropertySource(new ClassPathResource("application.properties"))
            );
            ctx.refresh();

            VoucherServiceBoot voucherServiceBoot = ctx.getBean(VoucherServiceBoot.class);
            ConcurrentRedeemService concurrentRedeemService = ctx.getBean(ConcurrentRedeemService.class);
            //RedeemServiceAtomic redeemServiceAtomic = ctx.getBean(RedeemServiceAtomic.class);

            voucherServiceBoot.createVoucher("v1", 100);
            System.out.println("Fetched "+ voucherServiceBoot.getVoucher("v1"));

            System.out.println("\n--- Running atomic redeem demo (pure Spring) ---");
            concurrentRedeemService.simulateSafe();
            //redeemServiceAtomic.atomicRedeem();
        }

//        try (var ctx = new AnnotationConfigApplicationContext()){
//            ctx.scan("com.example.boot");
//            ctx.refresh();
//
//            CounterBean c1 = ctx.getBean(CounterBean.class);
//            CounterBean c2 = ctx.getBean(CounterBean.class);
//
//            c1.increment();
//            c2.increment();
//
//            System.out.println("Counter1 value for the singleton: "+c1.getCount());
//            System.out.println("Counter2 value for the singleton: "+c2.getCount());
//
//            PrototypeCounterBean pc1 = ctx.getBean(PrototypeCounterBean.class);
//            PrototypeCounterBean pc2 = ctx.getBean(PrototypeCounterBean.class);
//
//            pc1.increment();
//            pc1.increment();
//
//            System.out.println("PrototypeCounter1 value: "+ pc1.getCount());
//            System.out.println("PrototypeCounter2 value: "+ pc2.getCount());
//        }
    }
}
