package first.robot

import first.robot.subsystems.drive.DriveTrain
import org.wpilib.command3.Scheduler
import org.wpilib.framework.OpModeRobot
import org.wpilib.vision.stream.CameraServer


class Robot : OpModeRobot() {

    // mechanisms / systems
    val driveTrain = DriveTrain()

    init {
        // this gets the packages that are defined in the enviroment and then fillter the operation pkgs out, and adds them to the driverstation. 
        val loader = ClassLoader.getPlatformClassLoader()
        val operations = loader.definedPackages.filter { pkg -> pkg.name == "first.robot.operations" }

        operations.forEach { pkg ->
            this.addAnnotatedOpModeClasses(pkg)
            println(pkg.name + " -> loaded!")
        }

        this.publishOpModes()
    }

    override fun driverStationConnected() {
        super.driverStationConnected()
        CameraServer.startAutomaticCapture()
    }

    override fun robotPeriodic() {
        super.robotPeriodic()
        Scheduler.getDefault().run()
    }

    override fun disabledInit() {
        super.disabledInit()
        Scheduler.getDefault().cancelAll()
    }
}

