package first.robot.subsystems.drive;

import static org.wpilib.units.Units.MetersPerSecond;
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

    private final Rotation2d currentAngle; 
    private final LinearVelocity currentVelocity; 

    /**
     * Holds information of a swerve module 
     * 
     * @param angle the angle of the state
     * @param velocity the velocity of the state
     */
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


    /**
     * 
     * Gets the vectors of each module according to their relative position on the chassis, from the center. 
     * 
     * @param speeds the speeds of the chassis
     * @param modules the modules that are being used in the drivetrain. 
     */
    static void updateStates(ChassisVelocities speeds, SwerveModule... modules) {
        Stream<SwerveModule> m = Arrays.stream(modules);

        updateStates(speeds, m);
    }

    /**
     * 
     * Gets the vectors of each module according to their relative position on the chassis, from the center. 
     * 
     * @param speeds the speeds of the chassis
     * @param modules the modules that are being used in the drivetrain. 
     */
    static void updateStates(ChassisVelocities speeds, Stream<SwerveModule> modules) {
        modules.forEach(m -> {
            Translation2d position = m.getModulePosition();
    
            double x = position.getX(); 
            double y = position.getY(); 

            double modX = speeds.vx - (speeds.omega * y); 
            double modY = speeds.vy + (speeds.omega * x); 

            double speed = Math.hypot(modX, modY); 
            Angle angle = Radians.of(Math.atan2(modY, modX)); 

            m.setHoldingModuleState(
                new ModuleState(
                    new Rotation2d(angle), 
                    LinearVelocity.ofBaseUnits(speed, Units.MetersPerSecond)
                )
            );
        });
    }

    /**
     * applies the current state a module is holding.
     * @param modules the modules that are being used in the drivetrain. 
     */
    static void applyStates(SwerveModule... modules) {
        Stream<SwerveModule> m = Arrays.stream(modules);
        applyStates(m);
    }

    /**
     * applies the current state a module is holding.
     * @param modules the modules that are being used in the drivetrain. 
     */
    static void applyStates(Stream<SwerveModule> modules) {
        modules.forEach(m -> {
            m.apply();
        });
    }
}