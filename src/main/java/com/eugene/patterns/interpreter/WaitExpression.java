package com.eugene.patterns.interpreter;

public class WaitExpression implements Expression {

    private int duration;

    public WaitExpression(int duration) {
        this.duration = duration;
    }

    @Override
    public void interpret(Context context) {
        context.waitSeconds(duration);
    }
}
