import first.robot.Robot
import org.wpilib.command3.Scheduler
import org.wpilib.opmode.Autonomous
import org.wpilib.opmode.PeriodicOpMode

@Autonomous(name = "MainAuto", group = "Main")
class MainAutomonus(val robot: Robot) : PeriodicOpMode() {

    override fun start() {
        super.start()
    }

    override fun end() {
        Scheduler.getDefault().cancelAll()
        super.end()
    }
}