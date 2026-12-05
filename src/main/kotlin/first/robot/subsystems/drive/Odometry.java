package first.robot.subsystems.drive;

import static org.wpilib.units.Units.Meters;
import java.util.function.Supplier;
import org.ejml.simple.SimpleMatrix;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Twist2d;
import org.wpilib.units.measure.Distance;

public class Odometry {
    
    private Pose2d currentPose = new Pose2d();

    private final SwerveModule[] modules; 
    private final Supplier<Rotation2d> gyro; 
    private final SimpleMatrix inverseKinimaticsMatrix;
    private final SimpleMatrix forwardKinimaticsMatrix;

    private final Distance[] prevPostions;


    public Odometry(Pose2d initialPose, Supplier<Rotation2d> gyro, SwerveModule... modules) {
        currentPose = initialPose;

        this.modules = modules; 
        this.gyro = gyro;

        prevPostions = new Distance[modules.length];

        inverseKinimaticsMatrix = new SimpleMatrix(modules.length * 2, 3);

        for (int i = 0; i < modules.length; i++) {
            var module = modules[i];

            inverseKinimaticsMatrix.setRow(i * 2, 0, 1.0, 0.0, -module.getModulePosition().getY());
            inverseKinimaticsMatrix.setRow(i * 2 + 1, 0, 0.0, 1.0, module.getModulePosition().getX());
        }
        
        forwardKinimaticsMatrix = inverseKinimaticsMatrix.pseudoInverse();

        for (int i = 0; i < modules.length; i++) {
            prevPostions[i] = modules[i].getDrivePosition();
        }
    }

    public Pose2d update() {
        SimpleMatrix moduleStatesVector = new SimpleMatrix(modules.length * 2, 1);

        for (int i = 0; i < modules.length; i++) {
            Distance delta = modules[i].getDrivePosition().minus(prevPostions[i]);
            Rotation2d angle = modules[i].getSteerPosition();

            double dx = delta.in(Meters) * angle.getCos();
            double dy = delta.in(Meters) * angle.getSin();

            moduleStatesVector.set(i * 2, 0, dx);
            moduleStatesVector.set(i * 2 + 1, 0, dy);

            prevPostions[i] = modules[i].getDrivePosition();
        }

        SimpleMatrix deltaVector = forwardKinimaticsMatrix.mult(moduleStatesVector);
        Twist2d twist2d = new Twist2d(deltaVector.get(0, 0), deltaVector.get(0, 1), deltaVector.get(0, 2));

        Pose2d newPose = currentPose.plus(twist2d.exp());

        Pose2d correctedPose = new Pose2d(
            newPose.getX(),
            newPose.getY(),
            gyro.get()
        );

        currentPose = correctedPose;

        return currentPose;
    }

    public void reset(Pose2d pose) {
        currentPose = pose; 
    }

    public Pose2d getCurrentPose() {
        return currentPose; 
    }
}
