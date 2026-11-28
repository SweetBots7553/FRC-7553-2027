
package first.robot

import first.robot.operations.MainTeleop
import first.robot.subsystems.drive.DriveTrain
import org.wpilib.command3.Scheduler
import org.wpilib.framework.OpModeRobot
import org.wpilib.opmode.Autonomous
import org.wpilib.opmode.PeriodicOpMode
import org.wpilib.opmode.Teleop

class Robot : OpModeRobot() {
    
    override fun driverStationConnected() {
        super.driverStationConnected()
        
    }
    
    override fun robotPeriodic() {
        super.robotPeriodic()
        Scheduler.getDefault().run()
    }
}


