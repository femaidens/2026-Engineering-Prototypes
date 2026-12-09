// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import frc.robot.Constants.OperatorConstants;
import frc.robot.commands.Autos;
import frc.robot.commands.ExampleCommand;
import frc.robot.subsystems.ExampleSubsystem;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.Trigger;


public class RobotContainer {
    
    private final Claw claw = new Claw(); 
    
    private final CommandXboxController operJoy =
        new CommandXboxController(OperatorConstants.OPERATOR_PORT);
  
    private final CommandXboxController m_driverController =
        new CommandXboxController(Constants.IntakeConstants.kDriverControllerPort);
  
    public RobotContainer() {
      configureBindings();
    }

    private void configureBindings() {

        operJoy.povRight().whileTrue(claw.openCmd());
        operJoy.povLeft().whileTrue(claw.closeCmd());
        operJoy.start().onTrue(claw.stopCmd());

    }

}
    