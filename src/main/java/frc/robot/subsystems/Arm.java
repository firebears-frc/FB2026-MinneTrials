package frc.robot.subsystems;

import static frc.robot.util.PhoenixUtil.*;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.FeedbackDevice;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;
import com.ctre.phoenix.motorcontrol.can.TalonSRXConfiguration;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import java.util.function.DoubleSupplier;

public class Arm extends SubsystemBase {
  private final TalonSRX ArmMotor = new TalonSRX(7);

  public Arm() {
    var config = new TalonSRXConfiguration();
    config.peakCurrentLimit = 60;
    config.continuousCurrentLimit = 45;
    config.peakCurrentDuration = 250;
    config.voltageCompSaturation = 12.0;
    config.primaryPID.selectedFeedbackSensor = FeedbackDevice.QuadEncoder;
    tryUntilOkV5(5, () -> ArmMotor.configAllSettings(config));
  }

  public Command MoveArm(DoubleSupplier supplier) {
    return Commands.run(
        () -> {
          double power = supplier.getAsDouble();
          if(Math.abs(power)>0.05){
             ArmMotor.set(ControlMode.PercentOutput, power);
          }
          else {
            ArmMotor.set(ControlMode.PercentOutput,0);
          }
        });
  }
}
