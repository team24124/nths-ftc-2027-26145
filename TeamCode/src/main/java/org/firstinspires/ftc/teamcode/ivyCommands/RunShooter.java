package org.firstinspires.ftc.teamcode.ivyCommands;

import static com.pedropathing.ivy.commands.Commands.infinite;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Shooter;

public class RunShooter {
    public static Command create(Shooter shooter){
        return Command.build()
                .setExecute(() -> {
                    shooter.run(true);
                })
                .setEnd(endCondition -> {
                    shooter.run(false);
                })
                .requiring(shooter);
    }
}
