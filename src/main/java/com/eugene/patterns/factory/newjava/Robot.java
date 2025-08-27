package com.eugene.patterns.factory.newjava;

public sealed interface Robot permits GuardRobot, CleaningRobot {
    void work();
}
