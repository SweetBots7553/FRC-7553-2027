
package first.robot

import first.robot.subsystems.drive.DriveTrain
import org.wpilib.command3.Scheduler
import org.wpilib.framework.OpModeRobot


class Robot : OpModeRobot() {
    
    val driveTrain = DriveTrain
    
    override fun robotPeriodic() {
        super.robotPeriodic()
        Scheduler.getDefault().run()
    }
        
}

