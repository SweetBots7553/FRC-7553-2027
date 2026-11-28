package first.robot.operations

import first.robot.subsystems.drive.DriveTrain
import org.wpilib.command3.Scheduler
import org.wpilib.opmode.PeriodicOpMode
import org.wpilib.opmode.Teleop

@Teleop(name="MainTeleop", group="Main")
class MainTeleop : PeriodicOpMode() {
    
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
