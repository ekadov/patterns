package com.eugene.patterns.factory;

public class Factory {
    public static Robot createRobot(RobotType robotType) {
        if (robotType.equals(RobotType.CLEANING)) {
            return new VacuumCleaningRobot();
        } else if (robotType.equals(RobotType.SECURITY)) {
            return new SecurityRobot();
        } else {
            throw new IllegalArgumentException("Unknown type");
        }
    }
}
