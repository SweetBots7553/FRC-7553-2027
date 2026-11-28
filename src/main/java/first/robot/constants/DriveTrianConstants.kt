package first.robot.constants

import com.revrobotics.spark.config.SparkMaxConfig
import org.wpilib.math.geometry.Translation2d
import org.wpilib.units.Units
import org.wpilib.units.measure.Distance
import kotlin.math.PI

object DriveTrianConstants {
    
    const val kFrontLeftForwardId = 0
    const val kFrontRightForwardId = 0
    const val kBackLeftForwardId = 0
    const val kBackRightForwardId = 0
    
    const val kFrontLeftSteerId = 0 
    const val kFrontRightSteerId = 0
    const val kBackLeftSteerId = 0 
    const val kBackRightSteerId = 0
    
    val kFrontLeftTranslation: Translation2d = Translation2d()
    val kFrontRightTranslation: Translation2d = Translation2d()
    val kBackLeftTranslation: Translation2d = Translation2d()
    val kBackRightTranslation: Translation2d = Translation2d()
            
    
    // m/s
    const val kSpeedFactor = 5.0
    
    // r/s
    const val kRotationFactor = 1.0 
    
    private val baseConfig: SparkMaxConfig
        get() {
           val config = SparkMaxConfig() 
            
           config.closedLoop.maxOutput(1.0)
           config.smartCurrentLimit(45)
            
           return config
        }
    
    private val kForwardMotorConfig: SparkMaxConfig 
        get() {
            val config = SparkMaxConfig()  
            config.apply(baseConfig)          
            
            return config  
        }
        
    private val kSteerMotorConfig: SparkMaxConfig 
        get() {
            val config = SparkMaxConfig()
            config.apply(baseConfig)
            
            config.closedLoop
                .positionWrappingEnabled(true)
                .positionWrappingInputRange(0.0, 1.0)
            
            return config
        }
        
    
    val kFrontLeftForwardConfig: SparkMaxConfig 
        get() {
            val config = SparkMaxConfig()
            config.apply(kForwardMotorConfig)
            
            return config 
        }
        
    val kFrontRightForwardConfig: SparkMaxConfig
        get() {
            val config = SparkMaxConfig()
            config.apply(kForwardMotorConfig)
            
            return config 
        }
        
    val kBackLeftForwardConfig: SparkMaxConfig 
        get() {
            val config = SparkMaxConfig()
            config.apply(kForwardMotorConfig)
            
            return config 
        }
        
    val kBackRightForwardConfig: SparkMaxConfig
        get() {
            val config = SparkMaxConfig()
            config.apply(kForwardMotorConfig)
            
            return config 
        }
        
    val kFrontLeftSteerConfig: SparkMaxConfig
        get() {
            val config = SparkMaxConfig()
            config.apply(kSteerMotorConfig)
            
            return config 
        }
        
    val kFrontRightSteerConfig: SparkMaxConfig
        get() {
            val config = SparkMaxConfig()
            config.apply(kSteerMotorConfig)
            
            return config 
        }
        
    val kBackLeftSteerConfig: SparkMaxConfig 
        get() {
            val config = SparkMaxConfig()
            config.apply(kSteerMotorConfig)
            
            return config 
        }
        
    val kBackRightSteerConfig: SparkMaxConfig
        get() {
            val config = SparkMaxConfig()
            config.apply(kSteerMotorConfig)
            
            return config 
        }
}

object ModuleConversionsConstants {

    // ratios
    
    private const val kForwardGearRatio = 0.0
    private const val kSteerGearRatio = 0.0
    
    private val kSteerDiameter: Distance get() = Units.Millimeter.of(0.0)
    private val kForwardDiameter: Distance get() = Units.Millimeter.of(0.0)
    
    // conversion factors 
    
    val kForwardPositionCoversionFactor = (kForwardDiameter.`in`(Units.Meters) * PI) / kForwardGearRatio
    val kForwardVelocityConversionFactor = kForwardPositionCoversionFactor / 60.0
    
    val kSteerPositionConversionFactor = (kSteerDiameter.`in`(Units.Meters) * PI) / kSteerGearRatio
    val kSteerVelocityConversionFactor = kSteerPositionConversionFactor / 60.0
}