package first.robot

import first.robot.subsystems.drive.DriveTrain
import org.wpilib.command3.Scheduler
import org.wpilib.framework.OpModeRobot
import org.wpilib.vision.stream.CameraServer


class Robot : OpModeRobot() {

    // mechanisms / systems
    val driveTrain = DriveTrain()

    override fun driverStationConnected() {
        CameraServer.startAutomaticCapture()
    }

    override fun robotPeriodic() {
        driveTrain.update()
        Scheduler.getDefault().run()
    }

    override fun disabledInit() {

    }
}

