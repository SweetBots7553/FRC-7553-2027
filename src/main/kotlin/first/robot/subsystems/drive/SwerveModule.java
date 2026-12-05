package first.robot.subsystems.drive;

import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.math.util.MathUtil;
import org.wpilib.units.measure.Distance;
import org.wpilib.units.measure.LinearVelocity;

abstract class SwerveModule {

    // position of the module relative to the center of the chassis
    private final Translation2d modulePosition;

    // the state that the module holds
    private ModuleState holdingState;  

    public SwerveModule(Translation2d position) {
        modulePosition = position;
    }

    abstract LinearVelocity getDriveVelocity(); 

    abstract Distance getDrivePosition();

    abstract LinearVelocity getSteerVelocity(); 

    abstract Rotation2d getSteerPosition(); 


    public void apply(ModuleState req) {
        holdingState = req;
        applyState(req);
    }

    abstract void applyState(ModuleState optimizedState);
    
    public Translation2d getModulePosition() {
        return modulePosition; 
    }

    /**
     * 
     * @return
     */
    public ModuleState optimizeModuleState(ModuleState req) {
        Rotation2d delta = Rotation2d.fromRadians(MathUtil.angleModulus(req.getAngle().getRadians()) - MathUtil.angleModulus(getSteerPosition().getRadians()));

        // if angle is more than 90 degrees then flip the direction of the motor and subtract 180 degrees. 
        if (Math.abs(delta.getDegrees()) > 90.0) {
            Rotation2d flippedAngle =  delta.minus(Rotation2d.fromDegrees(180.0));
            LinearVelocity velocity = holdingState.getVelocity().unaryMinus(); 

            return new ModuleState(flippedAngle, velocity);
        }

        return req;
    }

    public ModuleState getModuleState() {
        return new ModuleState(getSteerPosition(), getDriveVelocity());
    }
}
