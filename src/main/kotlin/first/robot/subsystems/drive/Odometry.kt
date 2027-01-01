package first.robot.subsystems.drive

import com.ctre.phoenix6.CANBus
import com.ctre.phoenix6.hardware.Pigeon2
import first.robot.constants.DriveTrainConstants
import org.wpilib.hardware.bus.CANPort
import org.wpilib.math.estimator.SwerveDrivePoseEstimator
import org.wpilib.math.geometry.Pose2d
import org.wpilib.math.kinematics.SwerveDriveKinematics
import org.wpilib.math.kinematics.SwerveDriveOdometry
import org.wpilib.math.kinematics.SwerveModulePosition
import org.wpilib.system.Timer

class Odometry(
    driveTrain: DriveTrain,
    kinematics: SwerveDriveKinematics,
    initPose: Pose2d,
) {
    private val positions: () -> Array<SwerveModulePosition> = { driveTrain.modulePositions }

    private val gyro: Pigeon2 = Pigeon2(DriveTrainConstants.kPigeonId, CANBus(DriveTrainConstants.kPigeonCAN))
    private val poseEstimator: SwerveDrivePoseEstimator = SwerveDrivePoseEstimator(
        kinematics,
        gyro.rotation2d,
        positions(),
        initPose
    )

    fun update() {
        // photon stuff


        poseEstimator.update(gyro.rotation2d, positions())
    }

    fun reset(resetPose: Pose2d) {
        poseEstimator.resetPosition(gyro.rotation2d, positions(), resetPose)
    }

    val pose: Pose2d get() = poseEstimator.estimatedPosition
}

