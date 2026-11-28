package first.robot.operations

import org.wpilib.command3.Scheduler
import org.wpilib.opmode.PeriodicOpMode
import org.wpilib.opmode.Teleop

@Teleop(name="MainTeleop", group="Main")
class MainTeleop : PeriodicOpMode() {    
    
    override fun start() {
        super.start()
    }

    override fun end() { 
        Scheduler.getDefault().cancelAll()
        super.end()
    }
}
