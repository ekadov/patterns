package com.eugene.patterns.interpreter;

import java.util.ArrayList;
import java.util.List;

public class ScriptParser {
    public static List<Expression> parse(String script) {
        List<Expression> expressions = new ArrayList<>();
        String[] commands = script.split(";");

        for (String command : commands) {
            command = command.trim();

            if (command.startsWith("move")) {
                String direction = command.split(" ")[1];
                expressions.add(new MoveExpression(direction));
            } else if (command.startsWith("wait")) {
                int seconds = Integer.parseInt(command.replaceAll("[^0-9]", ""));
                expressions.add(new WaitExpression(seconds));
            } else if (command.startsWith("attack")) {
                String target = command.split(" ")[1];
                expressions.add(new AttackExpression(target));
            }
        }

        return expressions;
    }
}
