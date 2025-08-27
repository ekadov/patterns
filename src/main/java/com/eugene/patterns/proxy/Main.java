package com.eugene.patterns.proxy;

public class Main {
    public static void main(String[] args) {
        PaymentService bankPaymentService = new BankPaymentService();
        PaymentService loggingServrice = new LoggingPaymentService(bankPaymentService);

        loggingServrice.pay("12345", 34.0978);
    }
}
