package com.eugene.patterns.interpreter;

public class AttackExpression implements Expression {

    private String target;

    public AttackExpression(String target) {
        this.target = target;
    }

    @Override
    public void interpret(Context context) {
        context.attack(target);
    }
}
