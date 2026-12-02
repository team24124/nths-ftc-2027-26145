package org.firstinspires.ftc.teamcode.opmodes.auton;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.api.Paths;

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

    private final Pose start = poseFactory.of(58.32, 7.9032, -90);
    private final Pose path1 = poseFactory.of(39.6629, 23.2394, 180);
    private final Pose penStroke = poseFactory.of(11.1293, 96.5487, 86.8549);
    private final Pose penStrokeThrough1 = poseFactory.of(34.8115, 31.3966, 0);
    private final Pose penStrokeThrough2 = poseFactory.of(30.2284, 40.2357, 0);
    private final Pose penStrokeThrough3 = poseFactory.of(26.5895, 49.491, 0);
    private final Pose penStrokeThrough4 = poseFactory.of(22.8896, 58.6554, 0);
    private final Pose penStrokeThrough5 = poseFactory.of(19.1017, 67.797, 0);
    private final Pose penStrokeThrough6 = poseFactory.of(16.0675, 77.2904, 0);
    private final Pose penStrokeThrough7 = poseFactory.of(13.3803, 86.8949, 0);

    private Robot robot;

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                ShooterRoutine.create(robot),
                follow(follower, path1()),
                follow(follower, penStroke())
        );
    }

    @Override
    public void runOpMode() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();

        robot = new Robot(hardwareMap, telemetry);

        waitForStart();
        schedule(autoRoutine());
        robot.gate.toggleGate(false);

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
    }

    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path penStroke() {
        return Paths.through(path1, penStrokeThrough1, penStrokeThrough2, penStrokeThrough3, penStrokeThrough4, penStrokeThrough5, penStrokeThrough6, penStrokeThrough7, penStroke).tangent();
    }
}
