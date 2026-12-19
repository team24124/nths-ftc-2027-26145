package org.firstinspires.ftc.teamcode.commands.builders;

import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Shooter;

public class RunShooter {
    public static Command create(Shooter s, Pose p) {
        return Command.build()
                .setExecute(() -> s.runShooter(true, p))
                .setEnd(endCondition -> s.runShooter(false, p))
                .requiring(s);
    }
}
