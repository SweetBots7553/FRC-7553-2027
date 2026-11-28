// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first

import first.robot.Robot
import org.wpilib.framework.OpModeRobot

class Main {
    fun main() {
        OpModeRobot.startRobot { Robot() }
    }
}