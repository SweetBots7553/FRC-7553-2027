package first.robot.subsystems.drive

import org.wpilib.math.estimator.PoseEstimator
import org.wpilib.math.estimator.SwerveDrivePoseEstimator
import org.wpilib.math.geometry.Pose2d
import org.wpilib.math.kinematics.SwerveDriveKinematics
import org.wpilib.system.Timer

class Telemetry(
    private val odometry: Odometry,
    kinematics: SwerveDriveKinematics,
    initPose: Pose2d
) {

    private val poseEstimator: SwerveDrivePoseEstimator =
        SwerveDrivePoseEstimator(kinematics, odometry.gyro.rotation2d, odometry.positions(), initPose)


    fun update() {


        odometry.update()
        poseEstimator.update(odometry.gyro.rotation2d, odometry.positions())
    }

    fun reset(resetPose: Pose2d) {
        odometry.reset(resetPose)
        poseEstimator.resetPose(resetPose)
    }

    val pose: Pose2d get() = poseEstimator.estimatedPosition

}