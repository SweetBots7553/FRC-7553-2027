package first.robot.subsystems.drive;

import static org.wpilib.units.Units.MetersPerSecond;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.math.geometry.Twist2d;
import org.wpilib.system.Timer;
import org.wpilib.units.measure.LinearVelocity;

class ModuleOdometry implements AutoCloseable {
    
    private Pose2d currentPose = new Pose2d();

    private final Stream<SwerveModule> modules; 
    private final Supplier<Rotation2d> gyro; 

    ModuleOdometry(Supplier<Rotation2d> gyro, SwerveModule... modules) {
        this.modules = Arrays.stream(modules); 
        this.gyro = gyro; 
    }

    private double lastTime = 0; 

    synchronized void update() {
        double currentTime = Timer.getMonotonicTimestamp();
        double dt = currentTime - lastTime;
        lastTime = currentTime; 

        List<Twist2d> translationMatrix = modules.map(m -> {
            Translation2d modulePosition = m.getModulePosition(); 
            LinearVelocity deltaVelocity = m.getVelocityDelta();
            Rotation2d deltaRotation = m.getRotationDelta(); 

            // module position
            double x = modulePosition.getX(); 
            double y = modulePosition.getY();
            // double rSquared = Math.pow(modulePosition.getX(), 2.0) + Math.pow(modulePosition.getY(), 2.0); 

            // the trigimetric ratios to the delta in the velocity
            double dx = deltaRotation.getCos() * deltaVelocity.in(MetersPerSecond) * dt; 
            double dy = deltaRotation.getSin() * deltaVelocity.in(MetersPerSecond) * dt; 


            return new Twist2d();
        }).collect(Collectors.toList()); 

        modules.forEach(m -> m.updateLast());

        Rotation2d robotRotation = gyro.get();




        currentPose = currentPose; 
    }

    synchronized void reset(Pose2d pose) {
        lastTime = 0; 
        currentPose = pose; 
    }

    synchronized Pose2d getCurrentPose() {
        return currentPose.relativeTo(resetPose); 
    }

    Pose2d getResetPose() {
        return resetPose; 
    }

    @Override 
    public void close() {
        modules.close();
    }
}
