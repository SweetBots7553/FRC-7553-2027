import first.robot.constants.DriveTrianConstants
import first.robot.subsystems.drive.DriveTrain
import org.wpilib.command3.button.CommandXboxController

import org.wpilib.math.util.MathUtil

object OperatorConstants {
    
    private const val kDeadBand = 0.2
    
    fun driverController(driveTrain: DriveTrain): CommandXboxController {
        val controller = CommandXboxController(0)
        
        driveTrain.defaultCommand = driveTrain.drive(
            { -MathUtil.applyDeadband(controller.leftX, kDeadBand) * DriveTrianConstants.kSpeedFactor }, 
            { -MathUtil.applyDeadband(controller.leftY, kDeadBand) * DriveTrianConstants.kSpeedFactor },
            { -MathUtil.applyDeadband(controller.leftY, kDeadBand) * DriveTrianConstants.kRotationFactor }
        )
        
        return controller
    }
    
    fun coDriverController(): CommandXboxController {
        val controller = CommandXboxController(1)
        
        
        return controller
    }
    
    
}