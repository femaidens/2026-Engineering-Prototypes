package frc.robot.subsystems;git add src


import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.ClawConstants;
import frc.robot.Ports;

public class Claw extends SubsystemBase {
    private final SparkMax motor = new SparkMax(Ports.CLAW_MOTOR_PORT, SparkLowLevel.MotorType.kBrushless);

    public Claw() {
        SparkMaxConfig config = new SparkMaxConfig();
        config.idleMode(IdleMode.kBrake);
        config.smartCurrentLimit((int) ClawConstants.CLAW_CURRENT_LIMIT);
        motor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    public void open() {
        motor.set(ClawConstants.CLAW_OPEN_SPEED);
    }

    public void close() {
        motor.set(ClawConstants.CLAW_CLOSE_SPEED);
    }

    public void stopMotor() {
        motor.set(0.0);
    }

    public Command openCmd() {
        return this.run(() -> open());
    }

    public Command closeCmd() {
        return this.run(() -> close());
    }

    public Command stopCmd() {
        return this.runOnce(() -> stopMotor());
    }
}

// package frc.robot.subsystems;

// import frc.robot.Constants;
// import frc.robot.Ports.CLawPorts;

// import edu.wpi.first.wpilibj2.command.Command;
// import edu.wpi.first.wpilibj2.command.SubsystemBase;
// import edu.wpi.first.math.MathUtil;
// import com.ctre.phoenix6.configs.TalonFXConfiguration;
// import com.ctre.phoenix6.hardware.TalonFX;
// import com.ctre.phoenix6.signals.NeutralModeValue;

// public class Claw extends SubsystemBase {

// private final TalonFX motor;

//     public Claw() {

//         //FIELD
//         motor = new TalonFX(ClawPorts.CLAW_MOTOR_PORT);
        
//         //CONSTRUCTER
//         TalonFXConfiguration motorConfig = new TalonFXConfiguration()

//         motorConfig.CurrentLimits.StatorCurrentLimitEnable = true;
// 		motorConfig.CurrentLimits.StatorCurrentLimit = Constants.CLAW_CURRENT_LIMIT;
//         motorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
//         motor.getConfigurator().apply(motorConfig);

//         //METHOD
//         public void setSpeed(double speed) {
//             motor.set(speed)
//         }

//         public void stopMotor() {
//             motor.set(0.0)
//         }

//         public void open() {
//             motor.set(Constants.CLAW_OPEN_SPEED)
//         }

//         public void close() {
//             motor.set(Constants.CLAW_CLOSE_SPEED)
//         }

            
//         //COMMANDS
//         public Command setSpeedCmd() {
//             return this.run(() -> setSpeed());
//         }

//         public Command stopCmd() {
//             return this.runOnce(() -> stop());
//         }

//         public Command openCmd() {
//             return this.run(() -> open());
//         }

//         public Command closeCmd() {
//             return this.run(() -> close());
//         }

//     }
//     }
