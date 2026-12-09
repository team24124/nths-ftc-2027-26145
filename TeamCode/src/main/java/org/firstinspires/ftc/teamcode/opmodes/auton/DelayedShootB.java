package org.firstinspires.ftc.teamcode.opmodes.auton;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import static org.firstinspires.ftc.teamcode.utility.PoseStorage.pose;
import static org.firstinspires.ftc.teamcode.utility.PoseStorage.team;
import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.ivyCommands.ShooterRoutine;
import static com.pedropathing.ivy.commands.Commands.waitMs;

@Autonomous(name = "Shoot Park Blue Delayed", group = "!")
public class DelayedShootB extends OpMode{
    private final PoseFactory poseFactory = PoseFactory.degrees().mirrorX(70.75).mirrorY(70.75);

    private final Pose start = poseFactory.of(60.7167, 131.8125, 90);
    private final Pose path1 = poseFactory.of(61.1097, 115.5938, 90);
    private final Pose point2Start = poseFactory.of(61.1097, 115.5938, 90);
    private final Pose point2 = poseFactory.of(13.1182, 115.5092, 90);
    private Robot robot;

    public Command autoRoutine() {
        return sequential(
                waitMs(15000),
                ShooterRoutine.create(robot),
                follow(robot.pd.follower, path1()),
                follow(robot.pd.follower, path2())
        );
    }

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    @Override
    public void init() {
        Scheduler.reset();
        pose = start;
        team = true;
        robot = new Robot(hardwareMap, telemetry);
        robot.pd.follower.update();
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        robot.pd.follower.update();
        Scheduler.execute();
        robot.tC.update();
    }

    @Override
    public void stop() {
        robot.stop();
    }
}
