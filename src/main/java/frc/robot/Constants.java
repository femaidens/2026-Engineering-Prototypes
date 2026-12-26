// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

/**
 * The Constants class provides a convenient place for teams to hold robot-wide numerical or boolean
 * constants. This class should not be used for any other purpose. All constants should be declared
 * globally (i.e. public static). Do not put anything functional in this class.
 *
 * <p>It is advised to statically import this class (or one of its inner classes) wherever the
 * constants are needed, to reduce verbosity.
 */
public final class Constants {
  public static class OperatorConstants {
    public static final int kDriverControllerPort = 0;
    public static final int shootermotor = 3;
    public static final int anglemotor = 3;
    public static final double kP = 0.5;
    public static final double kI = 0.3;
    public static final double kD = 0.2;
    public static final double shooterSpeed = 0.0;
    public static final double angleSpeed = 0.0;
  }

  public static class clawIntake {
    public static final double stopOpen = 0.0;
    public static final double mainMotorSpeed = 0.1;
    public static final double stopClose = 0.0;
    public static final double kP = 0;
    public static final double kI = 0;
    public static final double kD = 0;
    public static final int canID = 1;
  }

  public static class ClawConstants {
    public static final double CLAW_CURRENT_LIMIT = 20;
    public static final double CLAW_OPEN_SPEED = 0.1;
    public static final double CLAW_CLOSE_SPEED = -0.1;
  }

  public static class FootballIntakeConstants {
    public static final double horizontalMotorSpeed = 0.1;
    public static final double verticalMotorSpeed = 0.2;
  }
}