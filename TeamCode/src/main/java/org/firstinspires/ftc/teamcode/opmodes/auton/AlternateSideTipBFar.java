package org.firstinspires.ftc.teamcode.opmodes.auton;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.race;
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
import org.firstinspires.ftc.teamcode.ivyCommands.OpenFlowerIntaker;
import org.firstinspires.ftc.teamcode.ivyCommands.RunIntake;
import org.firstinspires.ftc.teamcode.ivyCommands.ShooterRoutine;
import org.firstinspires.ftc.teamcode.ivyCommands.ShooterRoutineRapid;

@Autonomous(name = "Delay 2 Flower B Far Park", group = "!")
public class AlternateSideTipBFar extends OpMode {

    private Robot robot;
    private final PoseFactory poseFactory = PoseFactory.degrees().mirrorX(70.75).mirrorY(70.75);

    private final Pose start = poseFactory.of(60.7167, 131.8125, 90);
    private final Pose path1 = poseFactory.of(61.1097, 115.5938, 90);
    private final Pose point2Start = poseFactory.of(61.1097, 115.5938, 90);
    private final Pose point2 = poseFactory.of(46.3314, 115.5092, 90);
    private final Pose point3 = poseFactory.of(46.4297, 127, 90);
    private final Pose point4 = poseFactory.of(46.5771, 116.1479, 90);
    private final Pose point5 = poseFactory.of(60.5797, 115.9023, 90);
    private final Pose point6 = poseFactory.of(61.0219, 130.8875, 90);
    private final Pose point7 = poseFactory.of(61.1201, 118.6045, 90);
    private final Pose point8 = poseFactory.of(30.2161, 117.8675, 90);
    private final Pose point9 = poseFactory.of(30.2161, 93.6599, 90);
    private final Pose point10 = poseFactory.of(15.6731, 93.8073, 90);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                waitMs(ConstantsAuto.delayTime),
                ShooterRoutineRapid.create(robot),

                follow(robot.pd.follower, path1()),
                follow(robot.pd.follower, path2()),
                race(
                        RunIntake.create(robot.intake),
                        OpenFlowerIntaker.create(robot.flowerIntaker),
                        sequential(
                                waitMs(500),
                                follow(robot.pd.follower, path3()),
                                waitMs(1500),
                                follow(robot.pd.follower, path4())
                        )
                ),
                follow(robot.pd.follower, path5()),
                follow(robot.pd.follower, path6()),
                ShooterRoutineRapid.create(robot),
                follow(robot.pd.follower, path7()),
                follow(robot.pd.follower, path8()),
                follow(robot.pd.follower, path9()),
                follow(robot.pd.follower, path10())
        );
    }



    public Path path1() {
        return Paths.line(start, path1).linear(start, path1);
    }

    public Path path2() {
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).constant(point3);
    }

    public Path path4() {
        return Paths.line(point3, point4).constant(point4);
    }

    public Path path5() {
        return Paths.line(point4, point5).constant(point5);
    }

    public Path path6() {
        return Paths.line(point5, point6).constant(point6);
    }

    public Path path7() {
        return Paths.line(point6, point7).constant(point7);
    }

    public Path path8() {
        return Paths.line(point7, point8).constant(point8);
    }

    public Path path9() {
        return Paths.line(point8, point9).constant(point9);
    }

    public Path path10() {
        return Paths.line(point9, point10).constant(point10);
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
