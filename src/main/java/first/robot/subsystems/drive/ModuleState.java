package first.robot.subsystems.drive;

import static org.wpilib.units.Units.Radians;

import java.util.Arrays;
import java.util.stream.Stream;

import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.math.kinematics.ChassisVelocities;
import org.wpilib.units.Units;
import org.wpilib.units.measure.Angle;
import org.wpilib.units.measure.LinearVelocity;

public class ModuleState {

    private Rotation2d currentAngle; 
    private LinearVelocity currentVelocity; 

    ModuleState(Rotation2d angle, LinearVelocity velocity) {
        this.currentAngle = angle; 
        this.currentVelocity = velocity; 
    }

    Rotation2d getAngle() {
        return currentAngle; 
    }

    LinearVelocity getVelocity() {
        return currentVelocity; 
    }

    static void updateStates(ChassisVelocities speeds, SwerveModule... modules) {
        Stream<SwerveModule> m = Arrays.stream(modules);

        updateStates(speeds, m);
    }

    // add field relative vector :3

    static void updateStates(ChassisVelocities speeds, Stream<SwerveModule> modules) {
        modules.forEach(m -> {
            Translation2d position = m.modulePosition;
    
            double x = position.getX(); 
            double y = position.getY(); 

            double modX = speeds.vx - (speeds.omega * y); 
            double modY = speeds.vy + (speeds.omega * x); 

            double speed = Math.hypot(modX, modY); 
            Angle angle = Radians.of(Math.atan2(modY, modX)); 

            m.setModuleState(
                new ModuleState(
                    new Rotation2d(angle), 
                    LinearVelocity.ofBaseUnits(speed, Units.MetersPerSecond)
                )
            );
        });
    }

    static void applyStates(SwerveModule... modules) {
        Stream<SwerveModule> m = Arrays.stream(modules);
        applyStates(m);
    }

    static void applyStates(Stream<SwerveModule> modules) {
        modules.forEach(m -> {
            m.applyState();
        });
    }
}