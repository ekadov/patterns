package com.eugene.patterns.templatemethod;

public abstract class CookingProcessor {
    public final void cookSoup() {
        fillWithWater();
        insertMeat();
        insertVegetables();
        insertSpices();
        boil();
    }

    protected void boil() {
        System.out.println("Boiling...");
    }

    protected abstract void insertSpices();

    protected void insertVegetables() {
        System.out.println("Inserting vegetables...");
    }

    protected abstract void insertMeat();

    protected void fillWithWater() {
        System.out.println("Filling with pure water...");
    }
}
