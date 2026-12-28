package org.firstinspires.ftc.teamcode.commands.routines;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.commands.builders.CloseGate;
import org.firstinspires.ftc.teamcode.commands.builders.OpenGate;
import org.firstinspires.ftc.teamcode.commands.builders.RunIntake;
import org.firstinspires.ftc.teamcode.commands.builders.RunShooter;
import org.firstinspires.ftc.teamcode.hardware.Robot;

@Config
public class ShooterRoutine {
    public static double ms = 500;

    public static Command create(Robot r) {
        return deadline(
                sequential(
                        OpenGate.create(r.g),
                        waitMs(ms), // CheckEmptyIntake.create(r.i),
                        CloseGate.create(r.g)
                ),
                RunIntake.create(r.i),
                RunShooter.create(r.s, r.db.follower.pose())
        );
    }
}
