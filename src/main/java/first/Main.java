// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first;

import org.wpilib.framework.OpModeRobot;

import first.robot.Robot;

public class Main {
    static void main(String... args) {
        OpModeRobot.startRobot(Robot::new);
    }
}


