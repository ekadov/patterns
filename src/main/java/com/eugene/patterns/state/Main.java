package com.eugene.patterns.state;

public class Main {
    public static void main(String[] args) {
        VendingMachine machine = new VendingMachine();

        machine.selectProduct();
        machine.insertCoin();
        machine.insertCoin();
        machine.giveTheProduct();
        machine.selectProduct();
        machine.giveTheProduct();
    }
}
