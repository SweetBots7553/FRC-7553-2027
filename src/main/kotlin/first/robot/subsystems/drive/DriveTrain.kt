package first.robot.subsystems.drive


import com.ctre.phoenix6.CANBus
import first.robot.constants.DriveTrainConstants
import org.wpilib.command3.Command
import org.wpilib.command3.Mechanism
import org.wpilib.hardware.bus.CANPort
import org.wpilib.math.kinematics.ChassisVelocities

object DriveTrain : Mechanism {

    // configuration of modules

    private val frontLeftModule = MixModule(DriveTrainConstants.kFrontLeftTranslation, CANPort.CAN_S2,
        CANPort.CAN_S2, DriveTrainConstants.kFrontLeftForwardId, DriveTrainConstants.kFrontLeftSteerId)
        
    private val frontRightModule = MixModule(DriveTrainConstants.kFrontRightTranslation, CANPort.CAN_S2,
        CANPort.CAN_S2, DriveTrainConstants.kFrontRightForwardId, DriveTrainConstants.kFrontRightSteerId)
        
    private val backLeftModule = MixModule(DriveTrainConstants.kBackLeftTranslation, CANPort.CAN_S2,
        CANPort.CAN_S2, DriveTrainConstants.kBackLeftForwardId, DriveTrainConstants.kBackLeftSteerId)
        
    private val backRightModule = MixModule(DriveTrainConstants.kBackRightTranslation, CANPort.CAN_S2,
        CANPort.CAN_S2, DriveTrainConstants.kBackRightForwardId, DriveTrainConstants.kBackRightSteerId)
    
    
    // config of motors
 
    // updates the states and then applies them
    private fun drive(speeds: ChassisVelocities) {
        ModuleState.applyVelocities(speeds, frontLeftModule, frontRightModule, backLeftModule, backRightModule)
    
    }

    // command for drive
    fun drive(x: () -> Double, y: () -> Double, r: () -> Double) = runRepeatedly {
            drive(ChassisVelocities(x(), y(), r()))
        }.named("drive")!!
}