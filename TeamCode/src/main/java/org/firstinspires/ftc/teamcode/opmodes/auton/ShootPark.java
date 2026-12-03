package org.firstinspires.ftc.teamcode.opmodes.auton;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

import static org.firstinspires.ftc.teamcode.utility.PoseStorage.pose;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.ivyCommands.ShooterRoutine;
import org.firstinspires.ftc.teamcode.pedro.Constants;

@Autonomous(name = "Shoot Park", group = "Autonomous")
public class ShootPark extends LinearOpMode {

    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose autothing = poseFactory.of(58.5549, 8.7861, 270);
    private final Pose path1 = poseFactory.of(23.1799, 33.6417, 270);
    private final Pose point2Start = poseFactory.of(23.1799, 33.6417, 270);
    private final Pose point2 = poseFactory.of(15.1586, 94.526, 270);

    private Robot robot;

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                ShooterRoutine.create(robot),
                follow(follower, path1()),
                follow(follower, path2())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(autothing);
        follower.update();

        robot = new Robot(hardwareMap, telemetry);

        waitForStart();
        schedule(autoRoutine());

        while (opModeIsActive()) {
            follower.update();
            Scheduler.execute();

            telemetry.addData("x", follower.pose().x());
            telemetry.addData("y", follower.pose().y());
            telemetry.addData("heading", follower.pose().heading());

            if (follower.currentPath() != null) {
                telemetry.addData("Current path distance remaining", follower.distanceToEndpoint());
                telemetry.addData("Path number", follower.pathIndex());
            }

            telemetry.update();
            robot.tC.update();
        }

        robot.stop();
        pose = follower.pose();
    }

    public Path path1() {
        return Paths.line(autothing, path1).linear(autothing, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }
}
