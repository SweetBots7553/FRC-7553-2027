package first.robot.operations

import first.robot.Robot
import org.wpilib.command3.Scheduler
import org.wpilib.opmode.Autonomous
import org.wpilib.opmode.PeriodicOpMode

@Autonomous(name = "MainAuto", group = "Main")
class MainAutomonus(private val robot: Robot) : PeriodicOpMode() {
    override fun start() {
        this.addPeriodic({ robot.driveTrain.update() }, 0.05)

        super.start()
    }

    override fun end() {
        super.end()
    }
}