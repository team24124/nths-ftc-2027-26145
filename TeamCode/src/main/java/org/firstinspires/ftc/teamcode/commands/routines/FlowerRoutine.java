package org.firstinspires.ftc.teamcode.commands.routines;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.api.Paths;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;

import org.firstinspires.ftc.teamcode.commands.builders.CloseFlowerIntake;
import org.firstinspires.ftc.teamcode.commands.builders.OpenFlowerIntake;
import org.firstinspires.ftc.teamcode.commands.builders.RunIntake;
import org.firstinspires.ftc.teamcode.hardware.Robot;

@Config
public class FlowerRoutine {
    public static double ms = 1000;

    public static Command create(Robot r, Pose in, Pose out, Pose end, boolean open, boolean close) {
        Pose cur = r.db.follower.pose();
        return deadline(
                sequential(
                        c(open, OpenFlowerIntake.create(r.fi)),
                        follow(r.db.follower, Paths.line(cur, in).linear(cur, in)),
                        deadline(
                                waitMs(ms), // CheckFullIntake.create(r.i),
                                sequential(
                                        // 5 jiggles
                                        follow(r.db.follower, Paths.line(in, out).linear(in, out)),
                                        follow(r.db.follower, Paths.line(out, in).linear(out, in)),
                                        follow(r.db.follower, Paths.line(in, out).linear(in, out)),
                                        follow(r.db.follower, Paths.line(out, in).linear(out, in)),
                                        follow(r.db.follower, Paths.line(in, out).linear(in, out)),
                                        follow(r.db.follower, Paths.line(out, in).linear(out, in)),
                                        follow(r.db.follower, Paths.line(in, out).linear(in, out)),
                                        follow(r.db.follower, Paths.line(out, in).linear(out, in)),
                                        follow(r.db.follower, Paths.line(in, out).linear(in, out)),
                                        follow(r.db.follower, Paths.line(out, in).linear(out, in))
                                )
                        ),
                        follow(r.db.follower, Paths.line(in, end).linear(in, end)),
                        c(close, CloseFlowerIntake.create(r.fi))
                ),
                RunIntake.create(r.i)
        );
    }

    private static Command c(boolean b, Command c) {
        return b ? c : Command.build().setDone(() -> true);
    }
}
