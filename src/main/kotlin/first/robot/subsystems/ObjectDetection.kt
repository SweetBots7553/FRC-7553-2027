package first.robot.subsystems

import org.wpilib.math.geometry.Pose3d
import org.wpilib.networktables.NetworkTableInstance

data class DetectedObject(
    val name: String, // is the name of the object
    val position: Pose3d, // guessed position of the object in meters 
    val velocity: Double, // guessed velocity m/s 
    val id: Int, // the id of the april tag or the amount of an object
    val weight: Double, // the propability that object is that object
)

data class DetectedAprilTag(
    val id: Int,
    val position: Pose3d
)

class ObjectDetection : AutoCloseable {

    private val nt = NetworkTableInstance.getDefault()
    private val table = nt.getTable("CameraDataTable")

    override fun close() {
        nt.close()
    }

    // val detectedObjects: List<DetectedObject>
    //     get() {
    //         table.)

    //     }
}