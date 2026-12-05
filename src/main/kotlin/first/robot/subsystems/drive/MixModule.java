package first.robot.subsystems.drive;

import static org.wpilib.units.Units.Meters;
import static org.wpilib.units.Units.MetersPerSecond;
import static org.wpilib.units.Units.Radians;
import static org.wpilib.units.Units.Rotations;
import static org.wpilib.units.Units.RotationsPerSecond;

import org.wpilib.hardware.bus.CANPort;
import org.wpilib.math.geometry.Rotation2d;
import org.wpilib.math.geometry.Translation2d;
import org.wpilib.units.measure.AngularVelocity;
import org.wpilib.units.measure.Distance;
import org.wpilib.units.measure.LinearVelocity;

import com.ctre.phoenix6.CANBus;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.controls.VelocityDutyCycle;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;

import first.robot.constants.DriveTrainConstants;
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

    public MixModule(Translation2d position, CANPort dirvingPort, CANPort steeringPort, int drivingId, int steeringId) {
        super(position); 
        
        drivingMotor = new TalonFX(drivingId, new CANBus(dirvingPort)); 
        steeringMotor = new SparkMax(steeringPort, steeringId, MotorType.kBrushless); 
    }

    void setConfigs(SparkMaxConfig steerConfig, TalonFXConfiguration driveConfig) {
        steeringMotor.configure(steerConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters); 
        drivingMotor.getConfigurator().apply(driveConfig); 
    }

    @Override
    LinearVelocity getDriveVelocity() {
        return MetersPerSecond.of(drivingMotor.getVelocity().getValue().in(RotationsPerSecond) * ModuleConversionsConstants.INSTANCE.getKDriveWheelCircumference());
    }

    @Override
    Distance getDrivePosition() {
       return Meters.of(drivingMotor.getPosition().getValue().in(Rotations) * ModuleConversionsConstants.INSTANCE.getKDriveWheelCircumference());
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
        double steerPositionSetpoint = optimizedState.getAngle().getRotations() / ModuleConversionsConstants.INSTANCE.getKSteerPositionConversionFactor();
        AngularVelocity linearVelocitySetpoint = RotationsPerSecond.of(
            optimizedState.getVelocity().in(MetersPerSecond) / ModuleConversionsConstants.INSTANCE.getKDriveWheelCircumference());

        VelocityVoltage req = new VelocityVoltage(linearVelocitySetpoint);

        steeringMotor.getClosedLoopController().setSetpoint(steerPositionSetpoint, ControlType.kPosition); 
        drivingMotor.setControl(req);
    }
}
