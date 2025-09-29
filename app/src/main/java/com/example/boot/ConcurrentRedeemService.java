package com.example.boot;

import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Component
public class ConcurrentRedeemService {

    private final RedeemableVoucher v = new RedeemableVoucher("v1", 100);

    public void simulateRace() throws InterruptedException {
        ExecutorService ex = Executors.newFixedThreadPool(10);

        Runnable attemptRedeem = () -> {
            if(!v.isRedeemed()){
                try{ Thread.sleep(10);} catch (Exception e) { e.printStackTrace(); }
                v.setRedeemed(true);
                System.out.println(Thread.currentThread().getName()+ " redeemed the voucher (vulnerable!");
            } else {
                System.out.println(Thread.currentThread().getName()+ " found already redeemed (vulnerable");
            }
        };
        for (int i = 0; i < 20; i++) {
            ex.submit(attemptRedeem);
        }

        ex.shutdown();
        while(!ex.isTerminated())
            Thread.sleep(50);
        System.out.println("Final redeemed (vulnerable): "+v.isRedeemed());
    }

    public void simulateSafe() throws InterruptedException {
        ExecutorService ex = Executors.newFixedThreadPool(10);

        Runnable attempRedeem = () -> {
            synchronized (v){
                if(!v.isRedeemed()){
                    try { Thread.sleep(10); } catch (InterruptedException e) {e.printStackTrace();}
                    v.setRedeemed(true);
                    System.out.println(Thread.currentThread().getName()+" redeemed the voucher (synchronised)!");
                } else {
                    System.out.println(Thread.currentThread().getName()+" found already redeemed (synchronized)");
                }
            }
        };
        for (int i = 0; i < 20; i++) {
            ex.submit(attempRedeem);
        }
        ex.shutdown();
        while(!ex.isTerminated())
            Thread.sleep(50);
    }
}
