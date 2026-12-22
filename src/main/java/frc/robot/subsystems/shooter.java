package frc.robot.subsystems;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj.DutyCycleEncoder;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.motorcontrol.PWMMotorController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import com.ctre.phoenix6.signals.NeutralModeValue;



public class shooter extends SubsystemBase{
        private final TalonFX shootermotor;
        private final TalonFX anglemotor;
        private final TalonFXConfiguration shootermotor;
        private final TalonFXConfiguration anglemotor;
        private final DutyCycleEncoder angleEncoder;
        private final ShooterPIDController PID;
}

    public class shooter{
        shootermotor = new TalonFX motor (Ports.Shooter.SHOOTERMOTOR);
        anglemotor = new TalonFX motor (Port.Shooter.ANGLEMOTOR);
        angleEncoder = new DutyCycleEncoder(Port.Shooter.ANGLEMOTOR);
        PID = new ShooterPIDController(Constants.clawIntake.kP,Constants.clawIntake.kI,Constants.clawIntake.kD);

        anglemotorConfig = new TalonFXconfiguration()
        angleMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.break
        anglemotor.getConfiguration.apply(angleMotorConfig)

        shootermotorConfig = new TalonFXconfiguration()
        shooterMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.angleConstants
        shootermotor.getConfiguration.apply(shooterMotorConfig)


        
        private Command shooterStart(){
            Return this.run((0) -> shooter.set(shooterConstants.SHOOTER_MOTOR));
        }
        
        private Command shooterStop(){
            Return this.run(shooter.set(shooterConstants.SHOOTER_MOTOR) -> (0));
        }

        private Command setAngle(){
            Return this.run(() -> angleMotor.set(angleConstants.ANGLE_MOTOR));
        }

        Override
        public void periodic() {
        }
    }

    
        

