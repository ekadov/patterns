package com.eugene.patterns.interpreter;

import java.util.List;

public class GameClient {
    public static void main(String[] args) {
        String script = "move north; wait 2s; attack enemy";
        Context context = new Context();
        List<Expression> expressions = ScriptParser.parse(script);

        for (Expression expression : expressions) {
            expression.interpret(context);
        }
    }
}
