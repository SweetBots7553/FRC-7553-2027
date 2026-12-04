package first.robot.subsystems.drive


import com.ctre.phoenix6.CANBus
import com.ctre.phoenix6.hardware.Pigeon2
import first.robot.constants.DriveTrainConstants
import org.wpilib.command3.Command
import org.wpilib.command3.Mechanism
import org.wpilib.hardware.bus.CANPort
import org.wpilib.math.kinematics.ChassisVelocities

object DriveTrain : Mechanism {

    // configuration of modules

    private val frontLeftModule: SparkModule = SparkModule(
        DriveTrainConstants.kFrontLeftTranslation,
        CANPort.CAN_S0, // CAN hat port
        DriveTrainConstants.kFrontLeftForwardId,
        DriveTrainConstants.kFrontLeftSteerId
    )

    private val frontRightModule: SparkModule = SparkModule(
        DriveTrainConstants.kFrontRightTranslation,
        CANPort.CAN_S0,
        DriveTrainConstants.kFrontRightForwardId,
        DriveTrainConstants.kFrontRightSteerId
    )

    private val backLeftModule: SparkModule = SparkModule(
        DriveTrainConstants.kBackLeftTranslation,
        CANPort.CAN_S0,
        DriveTrainConstants.kBackLeftForwardId,
        DriveTrainConstants.kBackLeftSteerId
    )

    private val backRightModule: SparkModule = SparkModule(
        DriveTrainConstants.kBackRightTranslation,
        CANPort.CAN_S0,
        DriveTrainConstants.kBackRightForwardId,
        DriveTrainConstants.kBackRightSteerId
    )

    // config sparks
    init {
        frontLeftModule.config(DriveTrainConstants.kFrontLeftForwardConfig, DriveTrainConstants.kFrontLeftSteerConfig)
        frontRightModule.config(
            DriveTrainConstants.kFrontRightForwardConfig,
            DriveTrainConstants.kFrontRightSteerConfig
        )
        backLeftModule.config(DriveTrainConstants.kBackLeftForwardConfig, DriveTrainConstants.kBackLeftSteerConfig)
        backRightModule.config(DriveTrainConstants.kBackRightForwardConfig, DriveTrainConstants.kBackRightSteerConfig)
    }

    // updates the states and then applies them
    private fun drive(speeds: ChassisVelocities) {
        ModuleState.updateStates(speeds, frontLeftModule, frontRightModule, backLeftModule, backRightModule)
        ModuleState.applyStates(frontLeftModule, frontRightModule, backLeftModule, backRightModule)
    }

    // command for drive
    fun drive(x: () -> Double, y: () -> Double, r: () -> Double): Command {
        return run { coRoutine ->
            drive(ChassisVelocities(x(), y(), r()))
        }.named("drive")
    }
}