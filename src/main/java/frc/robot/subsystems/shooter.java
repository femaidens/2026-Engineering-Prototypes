public class shooter extends SubsystemBase{
        private final TalonFX shootermotor;
        private final TalonFX anglemotor;
        private final TalonFXConfiguration shootermotor;
        private final TalonFXConfiguration anglemotor;
        private final DutyCycleEncoder angleEncoder:
        private final PIDController PID;
}

    public class shooter{
        shootermotor = new TalonFX motor (Ports.Shooter.SHOOTERMOTOR);
        anglemotor = new TalonFX motor (Port.Shooter.ANGLEMOTOR);
        angleEncoder = new DutyCycleEncoder();
        PIDCon


        anglemotorConfig = new TalonFXconfiguration()
        angleMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.break
        anglemotor.getConfiguration.apply(angleMotorConfig)


        shootermotorConfig = new TalonFXconfiguration()
        shooterMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.angleConstants
        shootermotor.getConfiguration.apply(shooterMotorConfig)

        private void shooterPID(){

        }

        private Command shooterSpeed(){
            Return this.run(() -> shooterMotor.set(shooterConstants.SHOOTER_MOTOR))
        }
        
        private Command shooterStart(){
            Return this.run((0) -> shooter.set(shooterConstants.SHOOTER_MOTOR))
        }
        
        private Command shooterStop(){
            Return this.run(shooter.set(shooterConstants.SHOOTER_MOTOR) -> (0))
        }

        private Command setAngle(){
            Return this.run(() -> angleMotor.set(angleConstants.ANGLE_MOTOR))
        }
    }

    
        

