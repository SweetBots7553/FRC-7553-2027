package first.robot.subsystems.drive


import first.robot.constants.DriveTrainConstants
import org.wpilib.command3.Mechanism
import org.wpilib.math.geometry.Pose2d
import org.wpilib.math.geometry.Rotation2d
import org.wpilib.math.kinematics.ChassisVelocities
import org.wpilib.math.kinematics.SwerveDriveKinematics
import org.wpilib.math.kinematics.SwerveModulePosition
import org.wpilib.math.kinematics.SwerveModuleVelocity

class DriveTrain : Mechanism {

    private val modules: List<Module>
    private val kinematics: SwerveDriveKinematics
    private val odometry: Odometry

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

        odometry = Odometry(this, kinematics, Pose2d())
    }

    // config of motors

    // updates the states and then applies them
    private fun drive(speeds: ChassisVelocities) {
        val velocities = kinematics.toSwerveModuleVelocities(speeds)
        val pairing = velocities.zip(modules)

        pairing.forEach { (v, m) -> m.setVelocity(v) }
    }

    /**
     * Sets the Chassis Speed, or Velocities
     * @return Drive Command
     */
    fun drive(x: () -> Double, y: () -> Double, r: () -> Double) = runRepeatedly {
        drive(ChassisVelocities(x(), y(), r()))
    }.named("drive")!!

    /**
     * Drive Relative to the Aliance team
     * @return Drive Command
     */
    fun driveRelative(x: () -> Double, y: () -> Double, r: () -> Double) = runRepeatedly {
        val heading = pose.rotation
        val v = ChassisVelocities(x(), y(), r())
        val relative = v.toFieldRelative(heading)

        drive(relative)
    }.named("drive_relative")!!

    // private var reqHeading = Rotation2d()

    // fun adjustHeading() = run {
    //     val currentHeading = pose.rotation
    //     val rotationDelta = reqHeading.relativeTo(currentHeading)


    // }.named("drive_adjust_heading")!!


    fun stop() = run {
        drive(ChassisVelocities())
    }.named("drive_stop")!!

    fun update() {
        odometry.update()
    }

    fun reset(resetPose: Pose2d) {
        odometry.reset(resetPose)
    }

    val modulePositions: Array<SwerveModulePosition> get() = modules.map { m -> m.position }.toTypedArray()

    val moduleVelocites: Array<SwerveModuleVelocity> get() = modules.map { m -> m.velocity }.toTypedArray()

    val pose: Pose2d get() = odometry.pose

}