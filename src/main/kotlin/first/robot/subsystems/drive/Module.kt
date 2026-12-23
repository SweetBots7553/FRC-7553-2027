package first.robot.subsystems.drive

import com.ctre.phoenix6.CANBus
import com.ctre.phoenix6.configs.FeedbackConfigs
import com.ctre.phoenix6.configs.TalonFXConfiguration
import com.ctre.phoenix6.controls.PositionDutyCycle
import com.ctre.phoenix6.controls.VelocityDutyCycle
import com.ctre.phoenix6.hardware.TalonFX
import com.revrobotics.PersistMode
import com.revrobotics.ResetMode
import com.revrobotics.spark.SparkLowLevel
import com.revrobotics.spark.SparkMax
import com.revrobotics.spark.config.SparkMaxConfig
import org.wpilib.hardware.bus.CANPort
import org.wpilib.math.geometry.Rotation2d
import org.wpilib.math.geometry.Translation2d
import org.wpilib.math.kinematics.SwerveModulePosition
import org.wpilib.math.kinematics.SwerveModuleVelocity
import org.wpilib.units.measure.Distance
import kotlin.math.PI

import org.wpilib.units.Units.Meters

data class ModuleCANID(val driveCANID: Int, val steerCANID: Int, val canPort: CANPort)

data class ModuleConversions(
    private val kDriveDiameter: Distance,
    val kSteerGearReduction: Double
) {
    val kSteerPositionConversionFactor: Double get() = 1.0 / kSteerGearReduction

    val kSteerVelocityConversionFactor: Double get() = kSteerPositionConversionFactor / 60.0

    val kDriveCircumference: Double get() = kDriveDiameter.`in`(Meters) * PI
}

class Module(
    val modulePosition: Translation2d,
    canID: ModuleCANID,
    private val conversions: ModuleConversions,
    driveConfig: TalonFXConfiguration,
    steerConfig: SparkMaxConfig
) {
    private val driveMotor: TalonFX = TalonFX(canID.driveCANID, CANBus(canID.canPort))
    private val steerMotor: SparkMax = SparkMax(canID.canPort, canID.steerCANID, SparkLowLevel.MotorType.kBrushless)

    init {
        driveMotor.configurator.apply(driveConfig)
        steerMotor.configure(steerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters)
    }

    fun setVelocity(v: SwerveModuleVelocity) {

        val currentAngle =
            Rotation2d.fromRotations(steerMotor.encoder.position.get() * conversions.kSteerPositionConversionFactor)

        // flips the direction of the drive motor and subtracts 180deg if the angle is past 90deg
        val optimized = v.optimize(currentAngle)

        // converts it into rotations
        val velocityReq = VelocityDutyCycle(v.velocity / conversions.kDriveCircumference)

        // applies gear ratio
        val angleSetpoint = v.angle.rotations * conversions.kSteerPositionConversionFactor

        steerMotor.closedLoopController.setSetpoint(
            angleSetpoint,
            SparkLowLevel.ControlType.kPosition
        )

        driveMotor.setControl(velocityReq)
    }

    val position: SwerveModulePosition
        get() {
            val p = SwerveModulePosition()

            p.distance = driveMotor.velocity.valueAsDouble * conversions.kDriveCircumference
            p.angle =
                Rotation2d.fromRotations(steerMotor.encoder.position.get() * conversions.kSteerPositionConversionFactor)

            return p
        }
}