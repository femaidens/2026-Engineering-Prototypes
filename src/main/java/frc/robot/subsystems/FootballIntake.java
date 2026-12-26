package frc.robot.subsystems;

import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.FootballIntakeConstants;
import frc.robot.Ports;

public class FootballIntake extends SubsystemBase {
    private final SparkMax horizontalMotor = new SparkMax(Ports.HORIZONTAL_MOTOR_PORT, SparkLowLevel.MotorType.kBrushless);
    private final SparkMax verticalMotor = new SparkMax(Ports.VERTICAL_MOTOR_PORT, SparkLowLevel.MotorType.kBrushless);

    public FootballIntake() {
        SparkMaxConfig config = new SparkMaxConfig();
        config.idleMode(IdleMode.kCoast);
        horizontalMotor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
        verticalMotor.configure(config, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    public void runFootballIntake() {
        horizontalMotor.set(FootballIntakeConstants.horizontalMotorSpeed);
        verticalMotor.set(FootballIntakeConstants.verticalMotorSpeed);
    }

    public void reverseFootballIntake() {
        horizontalMotor.set(-FootballIntakeConstants.horizontalMotorSpeed);
        verticalMotor.set(-FootballIntakeConstants.verticalMotorSpeed);
    }

    public void stopFootballIntake() {
        horizontalMotor.set(0.0);
        verticalMotor.set(0.0);
    }

    public Command runFootballIntakeCMD() {
        return this.run(() -> runFootballIntake());
    }

    public Command reverseFootballIntakeCMD() {
        return this.run(() -> reverseFootballIntake());
    }

    public Command stopFootballIntakeCMD() {
        return this.run(() -> stopFootballIntake());
    }
}