package first.robot.constants

import com.ctre.phoenix6.configs.TalonFXConfiguration
import com.revrobotics.spark.config.SparkBaseConfig
import com.revrobotics.spark.config.SparkMaxConfig
import org.wpilib.math.geometry.Translation2d
import org.wpilib.units.Units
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

    const val kFrontLeftForwardId = 0
    const val kFrontRightForwardId = 1
    const val kBackLeftForwardId = 2
    const val kBackRightForwardId = 3

    const val kFrontLeftSteerId = 4
    const val kFrontRightSteerId = 5
    const val kBackLeftSteerId = 6
    const val kBackRightSteerId = 7

    // this only if its a tangent to a circle. 

    // meters
    private const val kTrackWidth = 1.0

    val kFrontLeftTranslation: Translation2d = Translation2d(1.0, 1.0) * kTrackWidth
    val kFrontRightTranslation: Translation2d = Translation2d(1.0, -1.0) * kTrackWidth
    val kBackLeftTranslation: Translation2d = Translation2d(-1.0, 1.0) * kTrackWidth
    val kBackRightTranslation: Translation2d = Translation2d(-1.0, -1.0) * kTrackWidth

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
            config.closedLoop.positionWrappingInputRange(-0.2, 2.0)
            
            config.closedLoop.pid(0.0, 0.0, 0.0)
            
            
            return config
        }
        
    val kBaseDriveConfig: TalonFXConfiguration
        get() {
            val config = TalonFXConfiguration()
            
            config.Slot0.kP = 0.0
            config.Slot0.kI = 0.0
            config.Slot0.kD = 0.0
            
            config.Feedback.SensorToMechanismRatio = ModuleConversionsConstants.kDriveGearRatio
            
            return config
        } 
        
    
    
}

object ModuleConversionsConstants {

    // ratios

    const val kDriveGearRatio = 0.0
    const val kSteerGearRatio = 0.0

    val kSteerDiameter = Units.Millimeter.of(0.0)
    val kDriveDiameter = Units.Millimeter.of(0.0)

    // conversion factors 

    val kDriveWheelCircumference = (kDriveDiameter.`in`(Units.Meters) * PI)

    val kSteerPositionConversionFactor = 1.0 / kSteerGearRatio
    val kSteerVelocityConversionFactor = kSteerPositionConversionFactor / 60.0
}