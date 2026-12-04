package frc.robot.subsystems; // we are making subsystem

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Roller extends SubsystemBase {

  private final TalonSRX RollerMoter = new TalonSRX(5); // check canid

  private double targetDistance; // You can create variables to
  private double targetAngle; // store information and relay it
  // between commands that use
  // this subsystem

  public Roller() { // What to do when we create instance
  }

  public void StartMoter() { // For example, a method to store
    RollerMoter.set(TalonSRXControlMode.PercentOutput, 3.0 / 12.0);
  }

  public void StopMoter() { // For example, a method to store
    RollerMoter.set(TalonSRXControlMode.PercentOutput, 0.0 / 12.0);
  }

  public void ReverseMoter() { // For example, a method to store
    RollerMoter.set(TalonSRXControlMode.PercentOutput, -3.0 / 12.0);
  }
}
