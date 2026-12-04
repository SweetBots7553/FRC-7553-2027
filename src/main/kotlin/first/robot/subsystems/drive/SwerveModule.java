package first.robot.subsystems.drive;

import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.math.geometry.Twist2d;
import org.wpilib.units.Units;
import org.wpilib.units.measure.LinearVelocity;

abstract class SwerveModule {

    // position of the module relative to the center of the chassis
    private final Translation2d modulePosition;

    // the state that the module holds
    private ModuleState holdingState, appliedState;  

    SwerveModule(Translation2d position) {
        modulePosition = position;
    }

    abstract LinearVelocity getDriveVelocity(); 

    abstract Rotation2d getDrivePosition();

    abstract LinearVelocity getSteerVelocity(); 

    abstract Rotation2d getSteerPosition(); 


    void apply() {
        if (!appliedState.equals(holdingState)) {
            applyState();
            setAppliedModuleState(holdingState);
        }
    }

    abstract void applyState();
    
    Translation2d getModulePosition() {
        return modulePosition; 
    }

    ModuleState getHoldingModuleState() {
        return holdingState;
    }

    ModuleState getAppliedModuleState() {
        return appliedState;
    }
    
    /**
     * 
     * @return
     */
    ModuleState getOptimizedModuleState() {
        Rotation2d delta = holdingState.getAngle().minus(appliedState.getAngle()); 

        // if angle is more than 90 degrees then flip the direction of the motor and subtract 180 degrees. 
        if (Math.abs(delta.getDegrees()) > 90.0) {
            Rotation2d flippedAngle =  delta.minus(Rotation2d.fromDegrees(180.0));
            LinearVelocity velocity = holdingState.getVelocity().times(-1.0); 


            return new ModuleState(flippedAngle, velocity);
        }

        return holdingState; 
    }

    void setHoldingModuleState(ModuleState state) {
        this.holdingState = state; 
    }

    void setAppliedModuleState(ModuleState state) {
        this.appliedState = state; 
    }


    private LinearVelocity lastDriveVelocity = new LinearVelocity(0, 0, Units.MetersPerSecond); 
    private Rotation2d lastRotation = new Rotation2d(); 


    LinearVelocity getVelocityDelta() {
        return getDriveVelocity().minus(lastDriveVelocity);
    }

    Rotation2d getRotationDelta() {
        return getSteerPosition().minus(lastRotation); 
    }

    void updateLast() {
        lastDriveVelocity = getDriveVelocity();
        lastRotation = getSteerPosition();         
    }
}
