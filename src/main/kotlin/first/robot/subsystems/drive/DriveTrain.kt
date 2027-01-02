package first.robot.subsystems.drive


import com.ctre.phoenix6.Orchestra
import first.robot.constants.DriveTrainConstants
import org.wpilib.command3.Mechanism
import org.wpilib.math.geometry.Pose2d
import org.wpilib.math.geometry.Rotation2d
import org.wpilib.math.kinematics.ChassisVelocities
import org.wpilib.math.kinematics.SwerveDriveKinematics
import org.wpilib.math.kinematics.SwerveModulePosition
import org.wpilib.math.kinematics.SwerveModuleVelocity
import org.wpilib.system.Filesystem

class DriveTrain : Mechanism {

    private val modules: List<Module>
    private val kinematics: SwerveDriveKinematics
    private val odometry: Odometry
    private val music: DriveMusic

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

        // acts like a pointer so wont be an issue
        val motors = modules.map { m -> m.driveMotor }
        music = DriveMusic(motors)
    }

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

    // music

    fun musicPlay() = run {
        music.play()
    }.named("music_play")!!

    fun musicStop() = run {
        music.stop()
    }.named("music_stop")!!

    fun musicPause() = run {
        music.pause()
    }.named("music_pause")!!

}