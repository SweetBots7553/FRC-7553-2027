package first.robot.subsystems.drive


import com.ctre.phoenix6.CANBus
import com.ctre.phoenix6.hardware.TalonFX
import com.revrobotics.spark.SparkLowLevel.MotorType
import com.revrobotics.spark.SparkMax
import first.robot.constants.DriveTrainConstants
import org.wpilib.command3.Command
import org.wpilib.command3.Mechanism
import org.wpilib.hardware.bus.CANPort
import org.wpilib.math.geometry.Pose2d
import org.wpilib.math.geometry.Translation2d
import org.wpilib.math.kinematics.ChassisVelocities
import org.wpilib.math.kinematics.SwerveDriveKinematics

object DriveTrain : Mechanism {

    private val modules: List<Module>
    private val kinematics: SwerveDriveKinematics
    // private val telemetry: Telemetry

    init {

        // modules
        val frontleft = Module(
            DriveTrainConstants.kFrontLeftTranslation,
            DriveTrainConstants.kFrontLeftId,
            DriveTrainConstants.kModuleConversions,
            DriveTrainConstants.kBaseDriveConfig,
            DriveTrainConstants.kBaseSteeringConfig
        )

        val frontRight = Module(
            DriveTrainConstants.kFrontRightTranslation,
            DriveTrainConstants.kFrontRightId,
            DriveTrainConstants.kModuleConversions,
            DriveTrainConstants.kBaseDriveConfig,
            DriveTrainConstants.kBaseSteeringConfig
        )

        val backLeft = Module(
            DriveTrainConstants.kBackLeftTranslation,
            DriveTrainConstants.kBackLeftId,
            DriveTrainConstants.kModuleConversions,
            DriveTrainConstants.kBaseDriveConfig,
            DriveTrainConstants.kBaseSteeringConfig
        )

        val backRight = Module(
            DriveTrainConstants.kBackRightTranslation,
            DriveTrainConstants.kBackRightId,
            DriveTrainConstants.kModuleConversions,
            DriveTrainConstants.kBaseDriveConfig,
            DriveTrainConstants.kBaseSteeringConfig
        )

        // setting kinematics

        modules = listOf(frontleft, frontRight, backLeft, backRight)

        val translations = modules.map { m -> m.modulePosition }.toTypedArray()

        kinematics = SwerveDriveKinematics(*translations)

        // odometry
        val odometry = Odometry(modules.toTypedArray(), kinematics)

        // telemetry = Telemetry({}, odometry)

    }

    // config of motors

    // updates the states and then applies them
    private fun drive(speeds: ChassisVelocities) {
        val velocities = kinematics.toSwerveModuleVelocities(speeds)

        velocities.forEachIndexed { i, v ->
            val m = modules[i]

            m.setVelocity(v)
        }
    }

    // command for drive
    fun drive(x: () -> Double, y: () -> Double, r: () -> Double) = runRepeatedly {
        drive(ChassisVelocities(x(), y(), r()))
    }.named("drive")!!
}