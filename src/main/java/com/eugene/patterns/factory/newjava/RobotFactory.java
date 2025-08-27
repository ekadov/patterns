package com.eugene.patterns.factory.newjava;

import com.eugene.patterns.factory.RobotType;

public class RobotFactory {
    public static Robot create(RobotType robotType) {
        return switch (robotType) {
            case CLEANING -> new CleaningRobot();
            case SECURITY -> new GuardRobot();
        };
    }
}
