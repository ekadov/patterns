package com.eugene.patterns.factory.newjava;

import com.eugene.patterns.factory.RobotType;

public class Main {
    public static void main(String[] args) {
        Robot robot = RobotFactory.create(RobotType.CLEANING);
        robot.work();
        robot = RobotFactory.create(RobotType.SECURITY);
        robot.work();
    }
}
