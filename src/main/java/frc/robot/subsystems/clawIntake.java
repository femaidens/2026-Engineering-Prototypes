public class clawIntake extends SubsystemBase{
    private final TalonFX mainMotor;
    private final DutyCycleEncoder absoluteEncoder;
    private final PIDController PID;
    private final TalonFXConfiguration mainMotorConfig;

    public clawIntake(){
        //Add ports and channel
        absoluteEncoder = new DutyCycleEncoder();
        mainMotor = new TalonFX();
        PID = new PIDController(Constants.kP, Constants.kI, Constants.kD);

        mainMotorConfig = new TalonFXConfiguration();
        mainMotorConfig.MotorOutput.NeutralMode = NeutralModeValue.Brake;
        mainMotor.getConfigurator().apply(mainMotorConfig);
    }

    //methods or commands
    public Command setSpeed(){
        return this.run(() -> mainMotor.set(Constants.mainMotorSpeed));
    }
}
