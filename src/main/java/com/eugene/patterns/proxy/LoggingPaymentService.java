package com.eugene.patterns.proxy;

public class LoggingPaymentService implements PaymentService {

    private final PaymentService paymentService;

    public LoggingPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @Override
    public void pay(String account, double amount) {
        System.out.println("[LOG] Logging message started");
        paymentService.pay(account, amount);
        System.out.println("[LOG] Logging message finished");
    }
}
