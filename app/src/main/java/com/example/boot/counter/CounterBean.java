package com.example.boot.counter;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton") // default, but writing explicitly for clarity
public class CounterBean {
    private int count = 0;
    public CounterBean() {
        System.out.println("Constructor of the bean CounterBean");
    }

    @PostConstruct
    public void init() {
        System.out.println(">> @PostConstruct: initialization logic here");
    }

    public void increment() {
        this.count++;
    }
    public int getCount(){
        return this.count;
    }

    @PreDestroy
    public void cleanup() {
        System.out.println(">> @PreDestroy: cleanup logic here");
    }
}
