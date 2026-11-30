package frc.robot.subsystems;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

import com.ctre.phoenix6.configs.TalonFXConfiguration;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;


public class FootballInatke extents SubsystemBase {

    private final TalonFX horizontalMotor;
    private final TalonFX verticalMotor;

    public FootballInatake() {
        horizontalMotor = new TalonFX(//port and Can ID);
        verticalMotor = new TalonFX(//port and Can ID));
        configureTalonMotor (horizontalMotor, NeutralModeValue.Coast);
        configureTalonMotor (verticalMotor, NeutralModeValue.Coast );

    }
    public static void configureTalonMotor(TalonFX motor,  NeutralModeValue mode) {
        TalonFXConfiguration config = new TalonFXConfiguration();
        config.MotorOutput.NeutralMode = mode;
        motor.getConfigurator().apply(config);
    }

    public  void runFootballInatke() {
        horizontalMotor.set(speed:0.5);
        verticalMotor.set(speed:0.5);
    }

    public Command runFootballInatkeCMD(){
        return this.run (() -> runFootballInatke());
    }

    public  void reverseFootballInatke() {
        horizontalMotor.set(-0.5);
        verticalMotor.set(-0.5);
    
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