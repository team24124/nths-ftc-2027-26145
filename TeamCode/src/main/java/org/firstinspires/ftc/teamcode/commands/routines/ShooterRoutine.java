package org.firstinspires.ftc.teamcode.commands.routines;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.commands.builders.CheckEmptyIntake;
import org.firstinspires.ftc.teamcode.commands.builders.CloseGate;
import org.firstinspires.ftc.teamcode.commands.builders.OpenGate;
import org.firstinspires.ftc.teamcode.commands.builders.RunIntake;
import org.firstinspires.ftc.teamcode.commands.builders.RunShooter;
import org.firstinspires.ftc.teamcode.hardware.Robot;

@Config
public class ShooterRoutine {
    public static double bufferStart = 1000;
    public static double bufferEnd = 200;
    public static double spoolUp = 1000;
    public static double max = 3000;

    public static Command create(Robot r, boolean spool) {
        return sequential(
                waitMs(spoolUp),
                deadline(
                    sequential(
                            OpenGate.create(r.g),
                            waitMs(bufferStart),
                            CheckEmptyIntake.create(r.i),
                            waitMs(bufferEnd),
                            CloseGate.create(r.g)
                    ),
                    RunIntake.create(r.i),
                    RunShooter.create(r.s, r.db.follower.pose()),
                    waitMs(max)
                )
        );
    }
}
