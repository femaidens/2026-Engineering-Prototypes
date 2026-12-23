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
    private final SparkMaxConfiguration horizontalMotorConfig = new SparkMaxConfiguration();
    private final SparkMaxConfiguration verticalMotorConfig = new SparkMaxConfiguration();

    public FootballIntake() {
        horizontalMotor = new SparkMax(Ports.FootballIntake.HORIZONTAL_MOTOR, SparkLowLevel.MotorType.kBrushless);
        verticalMotor = new SparkMax(Ports.FootballIntake.VERTICAL_MOTOR, SparkLowLevel.MotorType.kBrushless);
        // configureSparkMaxMotor (horizontalMotor, NeutralModeValue.Coast);
        // configureSparkMaxMotor (verticalMotor, NeutralModeValue.Coast );
        horizontalMotorConfig = new SparkMaxConfig();
        horizontalMotor.idleMode(IdleMode.kCoast);
        horizontalMotor.configure(horizontalMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

        verticalMotorConfig = new SparkMaxConfig();
        verticalMotor.idleMode(IdleMode.kCoast);
        verticalMotor.configure(verticalMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

    }
    // public static void configureSparkMaxMotor(SparkMax motor,  NeutralModeValue mode) {
    //     SparkMaxConfiguration config = new SparkMaxConfiguration();
    //     config.MotorOutput.NeutralMode = mode;
    //     motor.getConfigurator().apply(config);
    // }

    public  void runFootballIntake() {
        horizontalMotor.set(Constants.FootballIntakeConstants.horizontalMotorSpeed);
        verticalMotor.set(Constants.FootballIntakeConstants.verticalMotorSpeed);
    }

    public Command runFootballIntakeCMD(){
        return this.run (() -> runFootballIntake());
    }

    public  void reverseFootballIntake() {
        horizontalMotor.set(-Constants.FootballIntakeConstants.horizontalMotorSpeed);
        verticalMotor.set(-Constants.FootballIntakeConstants.verticalMotorSpeed);
    
    }
    public Command reverseFootballIntakeCMD() {
        return this.run (() -> reverseFootballIntake());

    }

    public void stopFootballIntake() {
        horizontalMotor.set(0.0);
        verticalMotor.set(0.0);
    }

    public Command stopFootballIntakeCMD() {
        return this.run (()-> stopFootballIntake());
    }
}
