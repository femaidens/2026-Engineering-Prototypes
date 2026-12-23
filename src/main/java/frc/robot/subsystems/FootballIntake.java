package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;
import frc.robot.ports.Ports;
import frc.robot.RobotContainer;

import com.ctre.phoenix6.configs.SparkMaxConfiguration;
import com.ctre.phoenix6.hardware.SparkMax;
import com.ctre.phoenix6.signals.NeutralModeValue;



public class FootballIntake extends SubsystemBase {

    private final SparkMax horizontalMotor;
    private final SparkMax verticalMotor;

    public FootballIntake() {
        horizontalMotor = new SparkMax(Ports.FootballIntake.HORIZONTAL_MOTOR, SparkLowLevel.MotorType.kBrushless);
        verticalMotor = new SparkMax(Ports.FootballIntake.VERTICAL_MOTOR, SparkLowLevel.MotorType.kBrushless);
        // configureSparkMaxMotor (horizontalMotor, NeutralModeValue.Coast);
        // configureSparkMaxMotor (verticalMotor, NeutralModeValue.Coast );
        horizontalMotor = new SparkMaxConfig();
        horizontalMotor.idleMode(IdleMode.kCoast);
        horizontalMotor.configure(horizontalMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        verticalMotor = new SparkMaxConfig();
        verticalMotor.idleMode(IdleMode.kCoast);
        verticalMotor.configure(verticalMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    }
    // public static void configureSparkMaxMotor(SparkMax motor,  NeutralModeValue mode) {
    //     SparkMaxConfiguration config = new SparkMaxConfiguration();
    //     config.MotorOutput.NeutralMode = mode;
    //     motor.getConfigurator().apply(config);
    // }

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
        return this.run (()-> stopFootballInatke());
    }
}
