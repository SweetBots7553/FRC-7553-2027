
package first.robot

import org.wpilib.command3.Scheduler
import org.wpilib.framework.OpModeRobot
import org.wpilib.opmode.Autonomous
import org.wpilib.opmode.PeriodicOpMode
import org.wpilib.opmode.Teleop

class Robot : OpModeRobot() {

    override fun robotPeriodic() {
        super.robotPeriodic()
        Scheduler.getDefault().run()
    }
}

@Teleop (name="MainTeleop", group="Main")
class MainTeleop : PeriodicOpMode() {

    override fun start() {
        super.start()
    }

    override fun end() {
        super.end()
    }
}

@Autonomous (name="MainAuto", group="Main")
class MainAutomonus : PeriodicOpMode() {
    override fun start() {
        super.start()
    }

    override fun end() {
        super.end()
    }
}