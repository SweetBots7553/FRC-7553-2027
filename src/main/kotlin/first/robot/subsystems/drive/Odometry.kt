package first.robot.subsystems.drive

import com.ctre.phoenix6.CANBus
import com.ctre.phoenix6.hardware.Pigeon2
import first.robot.constants.DriveTrainConstants
import org.wpilib.hardware.bus.CANPort
import org.wpilib.math.geometry.Pose2d
import org.wpilib.math.kinematics.SwerveDriveKinematics
import org.wpilib.math.kinematics.SwerveDriveOdometry
import org.wpilib.math.kinematics.SwerveModulePosition
import org.wpilib.system.Timer

class Odometry(private val modules: Array<Module>, kinematics: SwerveDriveKinematics) {

    val positions: () -> Array<SwerveModulePosition> = {
        modules.map { m -> m.position }.toTypedArray()
    }

    val gyro: Pigeon2 = Pigeon2(DriveTrainConstants.kPigeonId, CANBus(CANPort.CAN_S2))

    val swerveOdometry: SwerveDriveOdometry =
        SwerveDriveOdometry(kinematics, gyro.rotation2d, positions())

    fun update() {
        swerveOdometry.update(gyro.rotation2d, positions())
    }

    fun reset(resetPose: Pose2d) {
        swerveOdometry.resetPosition(gyro.rotation2d, positions(), resetPose)
    }

    val pose: Pose2d get() = swerveOdometry.pose
}

