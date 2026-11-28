import first.robot.subsystems.drive.DriveTrain
import org.wpilib.command3.Scheduler
import org.wpilib.opmode.Autonomous
import org.wpilib.opmode.PeriodicOpMode

@Autonomous(name="MainAuto", group="Main")
class MainAutomonus : PeriodicOpMode() {
    
    val driveTrain = DriveTrain
    val driverController = OperatorConstants.driverController(driveTrain)
    
    
    override fun start() {
        super.start()
    }

    override fun end() {

        Scheduler.getDefault().cancelAll()
        super.end()
    }
}