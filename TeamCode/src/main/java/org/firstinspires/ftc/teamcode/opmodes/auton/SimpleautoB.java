package org.firstinspires.ftc.teamcode.opmodes.auton;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static org.firstinspires.ftc.teamcode.utility.PoseStorage.pose;
import static org.firstinspires.ftc.teamcode.utility.PoseStorage.team;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.ivyCommands.ShooterRoutine;

@Autonomous(name = "SimpleB", group = "!")
public class SimpleautoB extends OpMode{
    private final PoseFactory poseFactory = PoseFactory.degrees().mirrorX(70.75).mirrorY(70.75);

    private final Pose start = poseFactory.of(11.7813, 132.2056, 90);
    private final Pose path1 = poseFactory.of(14.5326, 118.1486, 90);

    private Robot robot;

    public Command autoRoutine() {
        return sequential(
                follow(robot.pd.follower, path1())
        );
    }

    public Path path1() {
        return Paths.line(start, path1).constant(path1);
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
