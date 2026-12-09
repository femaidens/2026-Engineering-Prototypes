package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.ports.Ports;
import frc.robot.RobotContainer;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;



public class FootballIntake extends SubsystemBase {

    private final TalonFX horizontalMotor;
    private final TalonFX verticalMotor;

    public FootballIntake() {
        horizontalMotor = new TalonFX(Ports.FootballIntake.HORIZONTAL_MOTOR, Constants.FootballIntakeConstants.canbus);
        verticalMotor = new TalonFX(Ports.FootballIntake.VERTICAL_MOTOR, Constants.FootballIntakeConstants.canbus);
        configureTalonMotor (horizontalMotor, NeutralModeValue.Coast);
        configureTalonMotor (verticalMotor, NeutralModeValue.Coast );

    }
    public static void configureTalonMotor(TalonFX motor,  NeutralModeValue mode) {
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.MotorOutput.NeutralMode = mode;
        motor.getConfigurator().apply(config);
    }

    public  void runFootballInatke() {
        horizontalMotor.set(Constants.FootballIntakeConstants.horizontalMotorSpeed);
        verticalMotor.set(Constants.FootballIntakeConstants.verticalMotorSpeed);
    }

    public Command runFootballInatkeCMD(){
        return this.run (() -> runFootballInatke());
    }

    public  void reverseFootballInatke() {
        horizontalMotor.set(-Constants.FootballIntakeConstants.horizontalMotorSpeed);
        verticalMotor.set(-Constants.FootballIntakeConstants.verticalMotorSpeed);
    
    }
    public Command reverseFootballInatkeCMD() {
        return this.run (() -> reverseFootballInatke());

    }

    public void stopFootballInatke() {
        horizontalMotor.set(0.0);
        verticalMotor.set(0.0);
    }

    public Command stopFootballInatkeCMD() {
        return this.run (()->stopFootballInatke());
    }
}