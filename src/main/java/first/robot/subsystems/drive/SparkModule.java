package first.robot.subsystems.drive;

import static org.wpilib.units.Units.MetersPerSecond;

import org.wpilib.hardware.bus.CANPort;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.units.measure.LinearVelocity;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

import first.robot.constants.ModuleConversionsConstants;


public class SparkModule extends SwerveModule {

    private final SparkMax forwardMotor; 
    private final SparkMax steerMotor;

    private SparkModule(Translation2d position) {
        super(position);
        forwardMotor = steerMotor = null; 
    }

    SparkModule(Translation2d position, CANPort canPort, int forwardId, int steerId) {
        super(position);

        forwardMotor = new SparkMax(canPort, forwardId, MotorType.kBrushless);
        steerMotor = new SparkMax(canPort, steerId, MotorType.kBrushless); 
    }

    @Override
    void applyState() {
        ModuleState state = this.getOptimizedModuleState(); 

        // converts into rotations
        double steerPositionSetpoint = state.getAngle().getRadians() / ModuleConversionsConstants.INSTANCE.getKSteerPositionConversionFactor();
        double linearSetpoint = state.getVelocity().in(MetersPerSecond) / ModuleConversionsConstants.INSTANCE.getKForwardVelocityConversionFactor();

        forwardMotor.getClosedLoopController().setSetpoint(linearSetpoint, ControlType.kVelocity); 
        steerMotor.getClosedLoopController().setSetpoint(steerPositionSetpoint, ControlType.kPosition);
    }

    void config(SparkMaxConfig forwardConfig, SparkMaxConfig rotationConfig) {
        forwardMotor.configure(forwardConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters); 
        steerMotor.configure(rotationConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    @Override
    LinearVelocity getDriveVelocity() {
        return MetersPerSecond.of(forwardMotor.getEncoder().getVelocity().get() * ModuleConversionsConstants.INSTANCE.getKForwardVelocityConversionFactor());
    }

    @Override
    Rotation2d getDrivePosition() {
        return Rotation2d.fromRadians(forwardMotor.getEncoder().getPosition().get() * ModuleConversionsConstants.INSTANCE.getKForwardPositionCoversionFactor()); 
    }

    @Override
    LinearVelocity getSteerVelocity() {
        return MetersPerSecond.of(steerMotor.getEncoder().getVelocity().get() * ModuleConversionsConstants.INSTANCE.getKSteerVelocityConversionFactor());
    }

    @Override
    Rotation2d getSteerPosition() {
        return Rotation2d.fromRadians(steerMotor.getEncoder().getPosition().get() * ModuleConversionsConstants.INSTANCE.getKSteerPositionConversionFactor()); 
    }
}
