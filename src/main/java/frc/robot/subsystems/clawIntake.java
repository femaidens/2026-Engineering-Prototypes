package frc.robot.subsystems;

import frc.robot.Constants;
import frc.robot.Ports;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.configs.TalonFXConfiguration;

public class clawIntake extends SubsystemBase{
    private final TalonFX mainMotor;
    private final DutyCycleEncoder absoluteEncoder;
    private final PIDController PID;
    private final TalonFXConfiguration mainMotorConfig;

    public clawIntake(){
        //Add ports and channel
        absoluteEncoder = new DutyCycleEncoder();
        mainMotor = new TalonFX(Ports.clawIntake.port, Constants.clawIntake.canID);
        PID = new PIDController(Constants.clawIntake.kP, Constants.clawIntake.kI, Constants.clawIntake.kD);

        mainMotorConfig = new TalonFXConfiguration();
        mainMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        mainMotor.getConfigurator().apply(mainMotorConfig);
    }

    //gets the value of the encoder
    public double getEncoder(){
        return absoluteEncoder.get();
    }

    //runs the motor at the speed as long as the motor is not open beyond the set encoder value where the claws align the holes
    public void setOpen(){
        while(getEncoder() < Constants.clawIntake.stopOpen){
            mainMotor.set(Constants.clawIntake.mainMotorSpeed);
        }
    }

    public void setClose(){
        while(getEncoder() > Constants.clawIntake.stopClose){
            mainMotor.set(-Constants.clawIntake.mainMotorSpeed);
        }
    }

    public void setOpenPID(double setpoint){
        mainMotor.setVoltage(pid.calculate(mainMotor.getPosition().getValueAsDouble(), setpoint));
    }

    public void setClosePID(double setpoint){
        mainMotor.setVoltage(pid.calculate(main.getPosition().getValueAsDouble(), setpoint));
    }

    //set open method as a command
    public Command setOpenCmd(){
        return this.run(() -> setOpen());
    }

    public Command setCloseCmd(){
        return this.run(() -> setClose());
    }

    public Command stopClawCmd(){
        return this.runOnce(() -> mainMotor.set(0));
    }

    @Override
    public void periodic(){
        SmartDashboard.putNumber("Encoder position ", absoluteEncoder.get())
    }
}
