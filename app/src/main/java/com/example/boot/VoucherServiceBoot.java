package com.example.boot;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public class VoucherServiceBoot {

    private final VoucherRepositoryBoot repositoryBoot;

    public VoucherServiceBoot(VoucherRepositoryBoot repositoryBoot){
        this.repositoryBoot = repositoryBoot;
    }

    public void createVoucher(String id, int amount){
        repositoryBoot.save(new VoucherBoot(id, amount));
    }

    public VoucherBoot getVoucher(String id){
        return repositoryBoot.find(id);
    }
}
