import first.robot.constants.DriveTrainConstants
import first.robot.subsystems.drive.DriveTrain
import org.wpilib.command3.button.CommandXboxController

import org.wpilib.math.util.MathUtil

object OperatorConstants {
    
    private const val kDeadBand = 0.2
    
    fun driverController(driveTrain: DriveTrain): CommandXboxController {
        val controller = CommandXboxController(0)
        
        driveTrain.defaultCommand = driveTrain.drive(
            { -MathUtil.applyDeadband(controller.leftX, kDeadBand) * DriveTrainConstants.kSpeedFactor }, 
            { -MathUtil.applyDeadband(controller.leftY, kDeadBand) * DriveTrainConstants.kSpeedFactor },
            { -MathUtil.applyDeadband(controller.leftY, kDeadBand) * DriveTrainConstants.kRotationFactor }
        )
        
        return controller
    }
    
    fun coDriverController(): CommandXboxController {
        val controller = CommandXboxController(1)
        
        
        return controller
    }
    
    
}