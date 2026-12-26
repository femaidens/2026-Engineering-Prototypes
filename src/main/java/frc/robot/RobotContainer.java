package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.commands.ExampleCommand;
import frc.robot.subsystems.Claw;
import frc.robot.subsystems.ExampleSubsystem;
import frc.robot.subsystems.clawIntake;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;
import frc.robot.subsystems.FootballIntake;

public class RobotContainer {
  private final ExampleSubsystem m_exampleSubsystem = new ExampleSubsystem();
  private final CommandXboxController m_driverController = new CommandXboxController(OperatorConstants.kDriverControllerPort);
  private final clawIntake clawIntake = new clawIntake();
  private final FootballIntake footballIntake = new FootballIntake();
  private final Claw claw = new Claw();
  private final CommandXboxController operJoy = new CommandXboxController(0);

  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    new Trigger(m_exampleSubsystem::exampleCondition)
        .onTrue(new ExampleCommand(m_exampleSubsystem));
    m_driverController.b().whileTrue(m_exampleSubsystem.exampleMethodCommand());

    operJoy.leftBumper().onTrue(clawIntake.setOpenCmd());
    operJoy.rightBumper().onTrue(clawIntake.setCloseCmd());
    operJoy.start().onTrue(clawIntake.stopClawCmd());

    operJoy.povRight().whileTrue(claw.openCmd()).onFalse(claw.stopCmd());
    operJoy.povLeft().whileTrue(claw.closeCmd()).onFalse(claw.stopCmd());
    operJoy.start().onTrue(claw.stopCmd());

    operJoy.b().whileTrue(footballIntake.runFootballIntakeCMD()).whileFalse(footballIntake.stopFootballIntakeCMD());
    operJoy.a().whileTrue(footballIntake.reverseFootballIntakeCMD()).whileFalse(footballIntake.stopFootballIntakeCMD());
  }

  public Command getAutonomousCommand() {
    return Autos.exampleAuto(m_exampleSubsystem);
  }
}