package frc.robot;
import com.ctre.phoenix6.CANBus;


public class Constants {
   public class FootballIntakeConstants {
        public static final double horizontalMotorSpeed = 1;
        public static final double verticalMotorSpeed = 2;
        public static final CANBus canBus =  new CANBus ("rio");
    } 
    public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
  }
}



  