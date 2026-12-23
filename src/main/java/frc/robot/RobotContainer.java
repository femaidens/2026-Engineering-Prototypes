
package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.subsystems.FootballIntakeSubsystem;
import frc.robot.Constants;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import edu.wpi.first.wpilibj2.command.button.CommandGenericHID;
import edu.wpi.first.wpilibj2.command.button.CommandJoystick;


public class RobotContainer {
  
  private final FootballIntake footballIntake = new FootballIntake();

      private final CommandXboxController operJoy =
      new CommandXboxController(OperatorConstants.OPERATOR_PORT);
  

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {

    operJoy.b().whileTrue(footballIntake.runFootballIntakeCMD()).whileFalse(footballIntake.stopFootballIntakeCMD());
    operJoy.a().whileTrue(footballIntake.reverseFootballIntakeCMD()).whileFalse(footballIntake.stopFootballIntakeCMD());
  
  }

  /**
   * Use this to pass the autonomous command to the main {@link Robot} class.
   *
   * @return the command to run in autonomous
   */
  public Command getAutonomousCommand() {
    // An example command will be run in autonomous
    return Autos.exampleAuto(m_exampleSubsystem);
  }
}
