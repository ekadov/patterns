package com.eugene.patterns.interpreter;

public class MoveExpression implements Expression {

    private String direction;

    public MoveExpression(String direction) {
        this.direction = direction;
    }

    @Override
    public void interpret(Context context) {
        context.move(direction);
    }
}
