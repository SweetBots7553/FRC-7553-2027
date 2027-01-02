package first.robot.subsystems.drive

import com.ctre.phoenix6.Orchestra
import com.ctre.phoenix6.hardware.TalonFX
import org.wpilib.system.Filesystem
import org.wpilib.tunable.Tunable
import org.wpilib.tunable.Tunables
import org.wpilib.tunable.Selectable
import java.io.File

class DriveMusic(motors: List<TalonFX>) {
    private val orchestra = Orchestra(motors)
    private val selector: Selectable<String> = Selectable<String>()

    // talonfx format of midi
    private val prefix = "chrp"

    init {
        val deploy = Filesystem.getDeployDirectory().absolutePath
        val dir = File("$deploy/sounds")

        val files: List<String> = dir.listFiles().map { f -> f.name }
        val chrpFiles = files.filter { c -> c.endsWith(".$prefix") }

        chrpFiles.forEach { c ->
            selector.add(c.removePrefix(".$prefix"), c)
        }
    }

    fun play() {
        if (orchestra.isPlaying) return

        // this might change
        if (orchestra.currentTime > 0.0) {
            orchestra.play()
            return
        }

        if (setSound(selector.selected)) {
            orchestra.play()
        }
    }

    fun stop() {
        if (orchestra.isPlaying) {
            orchestra.stop()
        }
    }

    fun pause() {
        if (orchestra.isPlaying) {
            orchestra.pause()
        }
    }

    private fun setSound(file: String): Boolean {
        val stat = orchestra.loadMusic("sounds/$file")
        return stat.isOK
    }
}