package com.eugene.patterns.state;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class SelectionState implements VendingState{
    VendingMachine machine;

    @Override
    public void insertCoin() {
        System.out.println("Coin had been already inserted");
    }

    @Override
    public void selectProduct() {
        System.out.println("Product selected");
        machine.setState(new GivingProductState(machine));
    }

    @Override
    public void giveTheProduct() {
        System.out.println("Select product at first");
    }
}
