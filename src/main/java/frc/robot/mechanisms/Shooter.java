package frc.robot.mechanisms;

import org.team4159.commandsv3backport.command3.Command;
import org.team4159.commandsv3backport.command3.Mechanism;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
import com.ctre.phoenix6.configs.TalonFXConfiguration;
// import com.ctre.phoenix6.controls.DutyCycleOut;
import com.ctre.phoenix6.controls.VelocityVoltage;

public class Shooter implements Mechanism {
  // input is how much percent power the motor outputs
  // private final DutyCycleOut dutyCycleRequest = new DutyCycleOut(0);
  // targets specific velocites
  private final VelocityVoltage velocityRequest = new VelocityVoltage(0);

  private final TalonFX shooter = new TalonFX(4);
  private final TalonFXConfiguration shooterConfig = new TalonFXConfiguration();

  public Shooter() {
    shooterConfig.Slot0.withKV(0.105).withKP(0.6);

    shooterConfig.MotorOutput.withInverted(InvertedValue.Clockwise_Positive);
    shooterConfig.CurrentLimits.withStatorCurrentLimit(120.0)
        .withStatorCurrentLimitEnable(true)
        .withSupplyCurrentLimit(40)
        .withSupplyCurrentLimitEnable(true);
    shooter.getConfigurator().apply(shooterConfig);
  }

  private void stop() {
    shooter.stopMotor();
  }

  private void drumSpeed(double rps) {
    // targets a velocity, which is rps
    shooter.setControl(velocityRequest.withVelocity(rps));
  }

  public Command drumCommand(double shooterSpeed) {
    return run(coroutine -> {
      drumSpeed(shooterSpeed);
      coroutine.park();
    })
        .whenExited(this::stop)
        .named("shoot");
  }

  public void debug() {
    System.out.println(shooter.getVelocity().getValueAsDouble());
  }

}
