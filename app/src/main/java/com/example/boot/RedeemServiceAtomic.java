package com.example.boot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

@Component
@Lazy
public class RedeemServiceAtomic {

   /* @Autowired
    @Value("${atomic.boolean}")
    private boolean initialValue;*/

    private final AtomicBoolean redeemed = new AtomicBoolean(false);

    public void atomicRedeem() throws InterruptedException{
        ExecutorService ex = Executors.newFixedThreadPool(10);

        Runnable attempt = () -> {
            if(redeemed.compareAndSet(false, true)){
                System.out.println(Thread.currentThread().getName()+ " redeemed (atomic)");
            } else {
                System.out.println(Thread.currentThread().getName()+ " found already redeemed (atomic)");
            }
        };
        for (int i = 0; i < 20; i++) {
            ex.submit(attempt);
        }
        ex.shutdown();

        while(!ex.isTerminated()){
            Thread.sleep(50);
        }

        System.out.println("Final redeemed (atomic) = "+redeemed.get());
    }
}
