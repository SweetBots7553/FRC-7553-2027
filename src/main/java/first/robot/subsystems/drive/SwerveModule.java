package first.robot.subsystems.drive;

import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.units.measure.LinearVelocity;

public abstract class SwerveModule {

    // position of the module relative to the center of the chassis
    final Translation2d modulePosition;
    
    // the state that the module holds
    private ModuleState state;  

    SwerveModule(Translation2d position) {
        modulePosition = position; 
    }

    abstract LinearVelocity getDriveVelocity(); 

    abstract Rotation2d getDrivePosition();

    abstract LinearVelocity getSteerVelocity(); 

    abstract Rotation2d getSteerPosition(); 

    abstract void applyState();
    
    ModuleState getModuleState() {
        return state;
    }

    void setModuleState(ModuleState state) {
        this.state = state; 
    }

    
}
