package first.robot.subsystems.drive;

import static org.wpilib.units.Units.MetersPerSecond;
import static org.wpilib.units.Units.Radians;

import java.util.stream.Stream;

import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.math.kinematics.ChassisVelocities;
import org.wpilib.units.measure.Angle;
import org.wpilib.units.measure.LinearVelocity;

public class ModuleState  {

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

    public Rotation2d getAngle() {
        return currentAngle; 
    }

    public LinearVelocity getVelocity() {
        return currentVelocity; 
    }

    public double getX() {
        return getAngle().getCos() * getVelocity().in(MetersPerSecond);
    }

    public double getY() {
        return getAngle().getSin() * getVelocity().in(MetersPerSecond);
    }

    /**
     * 
     * Gets the vectors of each module according to their relative position on the chassis, from the center. 
     * 
     * @param speeds the speeds of the chassis
     * @param modules the modules that are being used in the drivetrain. 
     */
    public static void applyVelocities(ChassisVelocities speeds, SwerveModule... modules) {
        for (SwerveModule m : modules) {
            Translation2d position = m.getModulePosition();
    
            double x = position.getX(); 
            double y = position.getY(); 

            double modX = speeds.vx - (speeds.omega * y); 
            double modY = speeds.vy + (speeds.omega * x); 

            double speed = Math.hypot(modX, modY); 
            Rotation2d angle = new Rotation2d(modX, modY); 

            ModuleState state = new ModuleState(angle, MetersPerSecond.of(speed)); 


            m.apply(m.optimizeModuleState(state));
        }
    }
}