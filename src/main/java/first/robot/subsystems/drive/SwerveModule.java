package first.robot.subsystems.drive;

import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.units.measure.LinearVelocity;

public abstract class SwerveModule {

    final Translation2d modulePosition;
    private ModuleState state;  

    SwerveModule(Translation2d position) {
        modulePosition = position; 
    }

    ModuleState getModuleState() {
        return state;
    }

    abstract LinearVelocity getDriveVelocity(); 

    abstract Rotation2d getDrivePosition();

    abstract LinearVelocity getSteerVelocity(); 

    abstract Rotation2d getSteerPosition(); 
    
    void setModuleState(ModuleState state) {
        this.state = state; 
    }

    abstract void applyState();
}
