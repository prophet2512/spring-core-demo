package com.example.boot.controller;

import com.example.boot.VoucherBoot;
import com.example.boot.VoucherServiceBoot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/voucher")
public class VoucherController {
    private final VoucherServiceBoot voucherService;

    public VoucherController(VoucherServiceBoot voucherService){
        this.voucherService = voucherService;
    }

    @PostMapping("/{id}")
    public String create(@PathVariable String id, @RequestParam int amount){
        voucherService.createVoucher(id, amount);
        return "Voucher: "+id+" created with amount "+amount;
    }

    @GetMapping("/{id}")
    public VoucherBoot get(@PathVariable String id){
        return voucherService.getVoucher(id);
    }

    @GetMapping("/hello")
    public String hello(){
        return "Hello from pure spring MVC!";
    }
}
