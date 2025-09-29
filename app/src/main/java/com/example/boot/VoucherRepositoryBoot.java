package com.example.boot;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class VoucherRepositoryBoot {
    private final Map<String, VoucherBoot> store = new ConcurrentHashMap<>();

    public void save(VoucherBoot v) {
        store.put(v.id(), v);
    }

    public VoucherBoot find(String id) {
        return store.get(id);
    }
}
