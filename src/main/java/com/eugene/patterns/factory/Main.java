package com.eugene.patterns.factory;

import static com.eugene.patterns.factory.RobotType.CLEANING;
import static com.eugene.patterns.factory.RobotType.SECURITY;

public class Main {
    public static void main(String[] args) {
        Robot robot1 = Factory.createRobot(CLEANING);
        robot1.work();
        robot1 = Factory.createRobot(SECURITY);
        robot1.work();
    }
}
