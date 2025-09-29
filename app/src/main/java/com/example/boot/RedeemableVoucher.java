package com.example.boot;

public class RedeemableVoucher {
    private final String id;
    private final int amount;
    private boolean redeemed = false;

    public RedeemableVoucher(String id, int amount){
        this.id = id;
        this.amount = amount;
    }

    public String getId(){
        return this.id;
    }

    public int getAmount() {
        return this.amount;
    }

    public boolean isRedeemed(){
        return this.redeemed;
    }

    public void setRedeemed(boolean redeemed){
        this.redeemed = redeemed;
    }
}
