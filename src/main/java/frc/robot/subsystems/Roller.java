package frc.robot.subsystems; // we are making subsystem

import static frc.robot.subsystems.drive.DriveConstants.currentLimit;
import static frc.robot.subsystems.drive.DriveConstants.leftLeaderCanId;
import static frc.robot.util.PhoenixUtil.tryUntilOkV5;

import com.ctre.phoenix.motorcontrol.TalonSRXControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix.motorcontrol.can.TalonSRXConfiguration;

import edu.wpi.first.wpilibj2.command.SubsystemBase;


public class Roller extends SubsystemBase {

private final TalonSRX RollerMoter = new TalonSRX(5); // check canid


  public Roller() { // What to do when we create instance

    var config = new TalonSRXConfiguration();
    
  config.peakCurrentLimit = 20;
  config.continuousCurrentLimit = 10;
  config.peakCurrentDuration = 250; 
  config.voltageCompSaturation = 12.0;

    tryUntilOkV5(5, () -> RollerMoter.configAllSettings(config));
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
