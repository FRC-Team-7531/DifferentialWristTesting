// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.commands.joystickMotorControl;
import frc.robot.Subsystem.SS_motor;

public class RobotContainer {
  private final SS_motor system1 = new SS_motor();

  private final CommandXboxController driver1 = new CommandXboxController(0);
  public final joystickMotorControl motorControl = new joystickMotorControl(system1, driver1);




  public RobotContainer() {
    configureBindings();
  }

  private void configureBindings() {
    driver1.x().onTrue(motorControl);
  }

  public Command getAutonomousCommand() {
    return Commands.print("No autonomous command configured");
  }

}
