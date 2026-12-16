// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;



import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Subsystem.SS_motor;
/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class joystickMotorControl extends Command {
  /** Creates a new setMotor_cmd. */
  public SS_motor var_motor;
  public CommandXboxController controller;

  public joystickMotorControl(SS_motor motorName, CommandXboxController controllerInput ) {
    var_motor = motorName;
    controller = controllerInput;
    addRequirements(var_motor);

    // Use addRequirements() here to declare subsystem dependencies.
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    var_motor.motorLeftSetPosition(0);
    var_motor.motorRightSetPosition(0);
    
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    double joystickValueX = controller.getLeftX();
    double joystickValueY = controller.getLeftY();
    double joystickLeftTrigger = controller.getLeftTriggerAxis();
    double joystickRightTrigger = controller.getRightTriggerAxis();
    SmartDashboard.putNumber("joystickLeftX",joystickValueX);
    SmartDashboard.putNumber("leftMotor",var_motor.getLeft());
    SmartDashboard.putNumber("joystickLeftY",joystickValueY);
    SmartDashboard.putNumber("RightMotor",var_motor.getRight());
    SmartDashboard.putNumber("rightSpeed",var_motor.getRightSpeed());
    SmartDashboard.putNumber("leftSpeed",var_motor.getLeftSpeed());
    var_motor.motorLeft(joystickLeftTrigger*0.1+joystickRightTrigger*-0.1 +joystickValueX*0.1);
    var_motor.motorRight(joystickLeftTrigger*-0.1+joystickRightTrigger*0.1+joystickValueX*0.1);
    //var_motor.motorLeft(joystickValueX*-0.1+joystickValueY*0.1);
    //var_motor.motorRight(joystickValueX*0.1+joystickValueY*0.1);

    
    /*if((var_motor.getLeft() > 20 && joystickValueX < 0) || (var_motor.getLeft() < -20 && joystickValueX > 0) || (var_motor.getLeft() < 20 && var_motor.getLeft() > -20)){
      var_motor.motorLeft(joystickValueX*0.1);
    }else{
      var_motor.motorLeft(0);
    }

    if((var_motor.getRight() > 20 && joystickValueY < 0) || (var_motor.getRight() < -20 && joystickValueY > 0) || (var_motor.getRight() < 20 && var_motor.getRight() > -20)){
      var_motor.motorRight(joystickValueY*0.1);
    }else{
      var_motor.motorRight(0);
     }
    
    //var_motor.motorLeft();
    System.out.println(var_motor.getLeft()); */
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {

  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    
    if(var_motor.getLeft() < 200 && var_motor.getLeft() > -200){
      return false;
    }else{
      var_motor.motorLeft(0);
      return true;
    }
      
  }
}
