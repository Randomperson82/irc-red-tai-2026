package frc.robot;

import static edu.wpi.first.units.Units.Seconds;

import org.team4159.commandsv3backport.command3.Command;

import frc.robot.mechanisms.Drivetrain;
import frc.robot.mechanisms.Shooter;
import frc.robot.mechanisms.Feeder;

public class AutoFactory {
    private AutoFactory() {}
    
    public static Command autoCommand(Drivetrain drivetrain, Shooter shooter, Feeder feeder) {
        return Command.requiring(drivetrain, shooter)
            .executing(coroutine -> {
                coroutine.await(drivetrain.autoDriveCommand(1, 1).withTimeout(Seconds.of(0.8)));
                coroutine.fork(shooter.drumCommand(.25).withTimeout(Seconds.of(15)));
                coroutine.wait(Seconds.of(7));
                coroutine.fork(feeder.feedCommand(.5).withTimeout(Seconds.of(3)));
                coroutine.await(drivetrain.autoDriveCommand(1, 1).withTimeout(Seconds.of(0.8)));
            })
            .named("auto");
        }
}

