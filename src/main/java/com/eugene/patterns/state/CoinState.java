package com.eugene.patterns.state;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class CoinState implements VendingState {
    private VendingMachine machine;

    @Override
    public void insertCoin() {
        System.out.println("Coin accepted");
        machine.setState(new SelectionState(machine));
    }

    @Override
    public void selectProduct() {
        System.out.println("Insert coin at first");
    }

    @Override
    public void giveTheProduct() {
        System.out.println("No product selected");
    }
}
