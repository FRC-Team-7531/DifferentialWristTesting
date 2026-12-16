// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystem;
import com.ctre.phoenix6.Orchestra;
import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class SS_motor extends SubsystemBase {
  
  public TalonFX m_left = new TalonFX(0, "rio");
  public TalonFX m_right = new TalonFX(2,"rio");  
  Orchestra orchestra = new Orchestra();
  /** Creates a new SS_motor. */
  public SS_motor() {}

  public void motorRight(double speed) {
    m_right.set(speed);
  }
  public void motorLeft(double speed) {
    m_left.set(speed);
  }
  public void motorLeftSetPosition(double position){
    m_left.setPosition(position);
  }
  public void motorRightSetPosition(double position){
    m_right.setPosition(position);
  }

  public double getLeft() {
    return m_left.getPosition().getValueAsDouble();
  }
  public double getRight() {
    return m_right.getPosition().getValueAsDouble();
  }
  public double getRightSpeed(){
    return m_right.getVelocity().getValueAsDouble();
  }
  public double getLeftSpeed(){
    return m_left.getVelocity().getValueAsDouble();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    //System.out.println("Hi...");
    

  }
}
