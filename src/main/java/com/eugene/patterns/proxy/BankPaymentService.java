package com.eugene.patterns.proxy;

public class BankPaymentService implements PaymentService {
    @Override
    public void pay(String account, double amount) {
        System.out.println("Payment from Bank to '%s' with amount: '%s'".formatted(account, amount));
    }
}
