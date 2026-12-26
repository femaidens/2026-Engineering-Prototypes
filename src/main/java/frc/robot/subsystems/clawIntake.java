package frc.robot.subsystems;

import frc.robot.Constants;
import frc.robot.Ports;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.SparkLowLevel;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;

public class clawIntake extends SubsystemBase{
    private final SparkMax mainMotor;
    private final DutyCycleEncoder absoluteEncoder;
    private final PIDController PID;
    private final SparkMaxConfig mainMotorConfig;

    public clawIntake(){
        //Add ports and channel
        absoluteEncoder = new DutyCycleEncoder(0);
        mainMotor = new SparkMax(Ports.clawIntake.port, SparkLowLevel.MotorType.kBrushless);
        PID = new PIDController(Constants.clawIntake.kP, Constants.clawIntake.kI, Constants.clawIntake.kD);

        mainMotorConfig = new SparkMaxConfig();
        //motorConfig.smartCurrentLimit(Constants.clawIntake.CURRENT_LIMIT);
        mainMotorConfig.idleMode(IdleMode.kBrake); // prevent coral from slipping out of outtake
        mainMotor.configure(mainMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    }

    //gets the value of the encoder
    // public double getEncoder(){
    //     return absoluteEncoder.get();
    // }

    //runs the motor at the speed as long as the motor is not open beyond the set encoder value where the claws align the holes
    public void setOpen(){
            mainMotor.set(Constants.clawIntake.mainMotorSpeed);
    }

    public void setClose(){
            mainMotor.set(-Constants.clawIntake.mainMotorSpeed);
    }

    // public void setOpenPID(double setpoint){
    //     mainMotor.setVoltage(pid.calculate(mainMotor.getPosition().getValueAsDouble(), setpoint));
    // }

    // public void setClosePID(double setpoint){
    //     mainMotor.setVoltage(pid.calculate(main.getPosition().getValueAsDouble(), setpoint));
    // }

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
        SmartDashboard.putNumber("Encoder position ", absoluteEncoder.get());
    }
}
