package first.robot.constants

import com.ctre.phoenix6.configs.CurrentLimitsConfigs
import com.ctre.phoenix6.configs.TalonFXConfiguration
import com.ctre.phoenix6.signals.NeutralModeValue
import com.revrobotics.spark.config.SparkBaseConfig
import com.revrobotics.spark.config.SparkMaxConfig
import first.robot.subsystems.drive.ModuleCANID
import first.robot.subsystems.drive.ModuleConversions
import org.wpilib.hardware.bus.CANPort
import org.wpilib.math.geometry.Translation2d
import org.wpilib.units.Units
import org.wpilib.units.Units.Meters
import org.wpilib.units.Units.Millimeters
import org.wpilib.units.measure.Distance
import kotlin.math.PI


/*
 * TODO: 
 *  get CANIDS
 *  invert coresponding motors
 *  PID tuning 
 *  Position wrapping tuning
 *  Translation Positions 
 *  Feedforward tuning
 * 
 *  Conversions
 *  gear ratios
 *  wheel diameters
 * 
 */

object DriveTrainConstants {

    // meters
    private val kTrackWidth = Millimeters.of(1.0)
    private val kTrackWidthMeters = kTrackWidth.`in`(Meters)

    val kFrontLeftTranslation: Translation2d = Translation2d(1.0, 1.0) * kTrackWidthMeters
    val kFrontRightTranslation: Translation2d = Translation2d(1.0, -1.0) * kTrackWidthMeters
    val kBackLeftTranslation: Translation2d = Translation2d(-1.0, 1.0) * kTrackWidthMeters
    val kBackRightTranslation: Translation2d = Translation2d(-1.0, -1.0) * kTrackWidthMeters

    val kFrontLeftId = ModuleCANID(0, 1, 0, CANPort.CAN_S2)
    val kFrontRightId = ModuleCANID(2, 3, 0, CANPort.CAN_S2)
    val kBackLeftId = ModuleCANID(3, 4, 0, CANPort.CAN_S2)
    val kBackRightId = ModuleCANID(5, 6, 0, CANPort.CAN_S2)

    const val kPigeonId = 0
    val kPigeonCAN = CANPort.CAN_S2

    // m/s
    const val kSpeedFactor = 5.0

    // r/s
    const val kRotationFactor = 1.0

    val kBaseSteeringConfig: SparkMaxConfig
        get() {
            val config = SparkMaxConfig()

            config.smartCurrentLimit(45)
            config.idleMode(SparkBaseConfig.IdleMode.kCoast)

            // ensures that the swerve takes the sortest path.
            config.closedLoop.positionWrappingEnabled(true)
            config.closedLoop.positionWrappingInputRange(0.0, 1.0)

            config.closedLoop.pid(0.0, 0.0, 0.0)


            return config
        }

    val kBaseDriveConfig: TalonFXConfiguration
        get() {
            val config = TalonFXConfiguration()

            config.Slot0.kP = 0.0
            config.Slot0.kI = 0.0
            config.Slot0.kD = 0.0

            config.Feedback.SensorToMechanismRatio = kDriveGearRatio

            return config
        }


    // conversions 
    private const val kDriveGearRatio = 0.0
    private const val kSteerGearRatio = 0.0

    private val kDriveDiameter = Units.Millimeter.of(0.0)

    val kModuleConversions: ModuleConversions =
        ModuleConversions(kDriveDiameter, kSteerGearRatio)
}

