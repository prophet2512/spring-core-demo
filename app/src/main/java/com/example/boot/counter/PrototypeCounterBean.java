package com.example.boot.counter;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class PrototypeCounterBean {

    private int count = 0;
    public void increment() {
        this.count++;
    }

    public int getCount(){
        return this.count;
    }

}
