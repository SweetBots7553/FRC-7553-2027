package first.robot.operations

import first.robot.Robot
import org.wpilib.command3.Scheduler
import org.wpilib.command3.button.CommandXboxController
import org.wpilib.opmode.PeriodicOpMode
import org.wpilib.opmode.Teleop

@Teleop(name = "MainTeleop", group = "Main")
class MainTeleop(val robot: Robot) : PeriodicOpMode() {

    override fun start() {
        super.start()

        val driveController = OperatorConstants.driverController(robot.driveTrain)
        // addPeriodic({ robot.driveTrain.update() }, 0.005)
    }

    override fun end() {
        Scheduler.getDefault().cancelAll()
        super.end()
    }
}
