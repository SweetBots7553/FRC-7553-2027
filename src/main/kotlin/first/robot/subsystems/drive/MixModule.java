package first.robot.subsystems.drive;

import static org.wpilib.units.Units.MetersPerSecond;
import static org.wpilib.units.Units.Radians;

import org.wpilib.hardware.bus.CANPort;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.units.measure.LinearVelocity;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityDutyCycle;
import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;

import first.robot.constants.ModuleConversionsConstants;

import com.revrobotics.spark.SparkLowLevel.ControlType;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;

public class MixModule extends SwerveModule {

    private final SparkMax steeringMotor; 
    private final TalonFX drivingMotor;

    private MixModule(Translation2d position) {
        super(position); 
        steeringMotor = null; 
        drivingMotor = null; 
    }

    MixModule(Translation2d position, CANBus dirvingBus, CANPort steeringPort, int drivingId, int steeringId) {
        super(position); 
        
        drivingMotor = new TalonFX(drivingId, dirvingBus); 
        steeringMotor = new SparkMax(steeringPort, steeringId, MotorType.kBrushless); 
    }


    void setConfigs(SparkMaxConfig steerConfig, TalonFXConfiguration driveConfig) {
        steeringMotor.configure(steerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters); 
        drivingMotor.getConfigurator().apply(driveConfig); 
    }


    @Override
    LinearVelocity getDriveVelocity() {
        return MetersPerSecond.of(drivingMotor.getVelocity().getValueAsDouble() * ModuleConversionsConstants.INSTANCE.getKForwardVelocityConversionFactor());
    }

    @Override
    Rotation2d getDrivePosition() {
       return Rotation2d.fromRadians(drivingMotor.getPosition().getValue().in(Radians) * ModuleConversionsConstants.INSTANCE.getKForwardPositionCoversionFactor());
    }

    @Override
    LinearVelocity getSteerVelocity() {
        return MetersPerSecond.of(steeringMotor.getAbsoluteEncoder().getVelocity().get() * ModuleConversionsConstants.INSTANCE.getKSteerVelocityConversionFactor());
    }

    @Override
    Rotation2d getSteerPosition() {
        return Rotation2d.fromRadians(steeringMotor.getAbsoluteEncoder().getPosition().get() * ModuleConversionsConstants.INSTANCE.getKSteerPositionConversionFactor());
    }

    @Override
    void applyState(ModuleState optimizedState) {
       
        double steerPositionSetpoint = optimizedState.getAngle().getRadians() / ModuleConversionsConstants.INSTANCE.getKSteerPositionConversionFactor();
        double linearVelocitySetpoint = optimizedState.getVelocity().in(MetersPerSecond) / ModuleConversionsConstants.INSTANCE.getKForwardVelocityConversionFactor();

        VelocityDutyCycle req = new VelocityDutyCycle(linearVelocitySetpoint);

        steeringMotor.getClosedLoopController().setSetpoint(steerPositionSetpoint, ControlType.kPosition); 
        drivingMotor.setControl(req); 
    }
}
