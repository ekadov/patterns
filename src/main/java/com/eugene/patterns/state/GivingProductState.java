package com.eugene.patterns.state;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class GivingProductState implements VendingState{
    VendingMachine machine;

    @Override
    public void insertCoin() {
        System.out.println("Coin had been already inserted");
    }

    @Override
    public void selectProduct() {
        System.out.println("Product had been selected");
    }

    @Override
    public void giveTheProduct() {
        System.out.println("Take the product");
        machine.setState(new CoinState(machine));
    }
}
