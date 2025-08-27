package com.eugene.patterns.state;

import lombok.Setter;

@Setter
public class VendingMachine {
    private VendingState state;

    public VendingMachine() {
        state = new CoinState(this);
    }

    public void insertCoin() {
        state.insertCoin();
    }

    public void selectProduct() {
        state.selectProduct();
    }

    public void giveTheProduct() {
        state.giveTheProduct();
    }
}
