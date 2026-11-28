package first.robot.subsystems.drive


import first.robot.constants.DriveTrianConstants
import org.wpilib.command3.Command
import org.wpilib.command3.Mechanism
import org.wpilib.hardware.bus.CANPort
import org.wpilib.math.kinematics.ChassisVelocities

object DriveTrain : Mechanism {
    
    // configuration of modules
    
    private val frontLeftModule: SparkModule = SparkModule(
        DriveTrianConstants.kFrontLeftTranslation, 
        CANPort.CAN_S0, // CAN hat port
        DriveTrianConstants.kFrontLeftForwardId, 
        DriveTrianConstants.kFrontLeftSteerId
    )
        
    private val frontRightModule: SparkModule = SparkModule(
        DriveTrianConstants.kFrontRightTranslation,
        CANPort.CAN_S0,
        DriveTrianConstants.kFrontRightForwardId,
        DriveTrianConstants.kFrontRightSteerId
    )
    
    private val backLeftModule: SparkModule = SparkModule(
        DriveTrianConstants.kBackLeftTranslation,
        CANPort.CAN_S0,
        DriveTrianConstants.kBackLeftForwardId,
        DriveTrianConstants.kBackLeftSteerId
    )
    
    private val backRightModule: SparkModule = SparkModule(
        DriveTrianConstants.kBackRightTranslation,
        CANPort.CAN_S0,
        DriveTrianConstants.kBackRightForwardId,
        DriveTrianConstants.kBackRightSteerId
    )
    
    // config sparks
    init {
        frontLeftModule.config(DriveTrianConstants.kFrontLeftForwardConfig, DriveTrianConstants.kFrontLeftSteerConfig)
        frontRightModule.config(DriveTrianConstants.kFrontRightForwardConfig, DriveTrianConstants.kFrontRightSteerConfig)
        backLeftModule.config(DriveTrianConstants.kBackLeftForwardConfig, DriveTrianConstants.kBackLeftSteerConfig)
        backRightModule.config(DriveTrianConstants.kBackRightForwardConfig, DriveTrianConstants.kBackRightSteerConfig)
    }
    
    // updates the states and then applies them
    private fun drive(speeds: ChassisVelocities) {
        ModuleState.updateStates(speeds, frontLeftModule, frontRightModule, backLeftModule, backRightModule)
        ModuleState.applyStates(frontLeftModule, frontRightModule, backLeftModule, backRightModule)
    }
    
    // command for drive
    fun drive(x: () -> Double, y: () -> Double, r: () -> Double): Command {
        return run { coRoutine ->
            drive(ChassisVelocities(x(), y(),r()))
        }.named("drive")
    }
}