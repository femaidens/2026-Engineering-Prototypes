package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.OperatorConstants;

public class shooter extends SubsystemBase {
    private final SparkMax shooterMotor = new SparkMax(OperatorConstants.shootermotor, SparkLowLevel.MotorType.kBrushless);
    private final SparkMax angleMotor = new SparkMax(OperatorConstants.anglemotor, SparkLowLevel.MotorType.kBrushless);

    public Command shooterStart() {
        return this.run(() -> shooterMotor.set(OperatorConstants.shooterSpeed));
    }

    public Command shooterStop() {
        return this.runOnce(() -> shooterMotor.set(0));
    }

    public Command setAngle() {
        return this.run(() -> angleMotor.set(OperatorConstants.angleSpeed));
    }
}

// package frc.robot.subsystems;
// import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
// import edu.wpi.first.wpilibj.DutyCycleEncoder;
// import edu.wpi.first.math.controller.PIDController;
// import edu.wpi.first.wpilibj.motorcontrol.PWMMotorController;
// import edu.wpi.first.wpilibj2.command.Command;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import com.ctre.phoenix6.signals.NeutralModeValue;
// import com.revrobotics.spark.SparkMax;
// import com.revrobotics.spark.config.SparkMaxConfig;
// import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
// import com.revrobotics.spark.SparkLowLevel;
// import com.revrobotics.spark.SparkBase.PersistMode;
// import com.revrobotics.spark.SparkBase.ResetMode;


// public class shooter extends SubsystemBase{
//         private final SparkMax shooterMotor;
//         private final SparkMax angleMotor;
//         private final SparkMaxConfiguration shooterMotor;
//         private final SparkMaxConfiguration angleMotor;
//         private final DutyCycleEncoder angleEncoder;
//         private final ShooterPIDController PID;
//         private final SparkMaxConfig mainMotorConfig;
// }

//     public class shooter{
//         shooterMotor = new SparkMax(Ports.Shooter.shooterMotor, SparkLowLevel.MotorType.kBrushless);
//         angleMotor = new SparkMax(Ports.Shooter.angleMotor, SparkLowLevel.MotorType.kBrushless);
//         angleEncoder = new DutyCycleEncoder();
//         PID = new ShooterPIDController(Constants.clawIntake.kP,Constants.clawIntake.kI,Constants.clawIntake.kD);

//         angleMotorConfig = new SparkMaxConfig()
//         angleMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.brake
//         // angleMotor.getConfiguration.apply(angleMotorConfig)
//         angleMotor.configure(angleMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

//         shooterMotorConfig = new SparkMaxConfig()
//         shooterMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.angleConstants
//         // shooterMotor.getConfiguration.apply(shooterMotorConfig)
//         shooterMotor.configure(angleMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        
//         private Command shooterStart(){
//             return this.run((0) -> shooter.set(shooterConstants.SHOOTER_MOTOR));
//         }
        
//         private Command shooterStop(){
//             return this.runOnce(shooter.set(shooterConstants.SHOOTER_MOTOR) -> (0));
//         }

//         private Command setAngle(){
//             return this.run(() -> angleMotor.set(angleConstants.ANGLE_MOTOR));
//         }

//         @Overrides
//         public void periodic() {
//         }
//     }
