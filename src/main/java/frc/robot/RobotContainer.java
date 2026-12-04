// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import org.team4159.commandsv3backport.command3.Command;
import org.team4159.commandsv3backport.command3.Trigger;
import org.team4159.commandsv3backport.command3.button.CommandNiDsXboxController;

import frc.robot.mechanisms.Drivetrain;
import frc.robot.mechanisms.Shooter;
import frc.robot.mechanisms.Feeder;

public class RobotContainer {
  //initalizing objects

  private final Drivetrain drivetrain = new Drivetrain();
  public final CommandNiDsXboxController controller = new CommandNiDsXboxController(0);
  private final Command driveCommand = drivetrain.driveCommand(controller);
  public final Shooter shooter = new Shooter();
  private final Feeder feederWrapper = new Feeder();

  private final Trigger longShot = controller.y();
  private final Trigger shortShot = controller.b();
  private final Trigger reverseFeeder = controller.x();
  private final Trigger idkShot = controller.a();
  private final Trigger feeder = controller.rightBumper();

  public RobotContainer() {
    drivetrain.setDefaultCommand(driveCommand);
    configureBindings();
  }

  private void configureBindings() {
    // the drum is measured in rotaitons per seconds btw.

    // 11 feet
    longShot.toggleOnTrue(shooter.drumCommand(48));
    // 5 feet
    shortShot.toggleOnTrue(shooter.drumCommand(30));
    // didnt measure yet
    idkShot.toggleOnTrue(shooter.drumCommand(25));

    reverseFeeder.whileTrue(feederWrapper.feedCommand(-0.7));
    feeder.whileTrue(feederWrapper.feedCommand(0.7));
  }

  public Command getAutonomousCommand() {


    return AutoFactory.autoCommand(drivetrain, shooter, feederWrapper);
  }
}
