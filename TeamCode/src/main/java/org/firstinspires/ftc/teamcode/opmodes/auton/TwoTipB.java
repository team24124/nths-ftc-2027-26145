package org.firstinspires.ftc.teamcode.opmodes.auton;

import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.api.Paths;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static org.firstinspires.ftc.teamcode.utility.PoseStorage.pose;
import static org.firstinspires.ftc.teamcode.utility.PoseStorage.team;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.ivyCommands.CloseFlowerIntaker;
import org.firstinspires.ftc.teamcode.ivyCommands.OpenFlowerIntaker;
import org.firstinspires.ftc.teamcode.ivyCommands.ShooterRoutine;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

@Autonomous(name = "TwoTipB", group = "!")
public class TwoTipB extends OpMode {

    private Robot robot;
    private final PoseFactory poseFactory = PoseFactory.degrees().mirrorX(70.75).mirrorY(70.75);

    private final Pose shootsetup1 = poseFactory.of(57.967, 8.7376, 270);
    private final Pose path1 = poseFactory.of(57.844, 18.5578, 270);
    private final Pose path0Start = poseFactory.of(57.844, 18.5578, 180);
    private final Pose path0 = poseFactory.of(45.7655, 8.6577, 180);
    private final Pose gardengrab = poseFactory.of(9.8988, 8.5851, -179.8841);
    private final Pose path1_2Start = poseFactory.of(9.8988, 8.5851, 180);
    private final Pose path1_2 = poseFactory.of(28.2139, 49.0517, 180);
    private final Pose path2 = poseFactory.of(28.5828, 121.5843, 89.7087);
    private final Pose path3Start = poseFactory.of(28.5828, 121.5843, 90);
    private final Pose path3 = poseFactory.of(59.8086, 122.199, 90);
    private final Pose shootsetup2 = poseFactory.of(59.8086, 131.788, 90);
    private final Pose path4Start = poseFactory.of(59.8086, 131.788, 90);
    private final Pose path4 = poseFactory.of(60.0545, 116.9127, 90);
    private final Pose path5Start = poseFactory.of(60.0545, 116.9127, 90);
    private final Pose path5 = poseFactory.of(46.5315, 116.9127, 90);
    private final Pose path6Start = poseFactory.of(46.5315, 116.9127, 90);
    private final Pose path6 = poseFactory.of(24.7717, 116.9742, 90);
    private final Pose path7Start = poseFactory.of(24.7717, 116.9742, 90);
    private final Pose path7 = poseFactory.of(25.1405, 45.9783, 90);
    private final Pose flower1 = poseFactory.of(14.0762, 46.1012, 179.3634);
    private final Pose path8Start = poseFactory.of(14.0762, 46.1012, 180);
    private final Pose path8 = poseFactory.of(21.3295, 46.1012, 180);
    private final Pose path9Start = poseFactory.of(21.3295, 46.1012, 180);
    private final Pose path9 = poseFactory.of(20.9607, 121.3384, 180);
    private final Pose path10Start = poseFactory.of(20.9607, 121.3384, 180);
    private final Pose path10 = poseFactory.of(59.9316, 121.4613, 180);
    private final Pose shootsetup3 = poseFactory.of(59.9316, 131.6651, 90);
    private final Pose path11 = poseFactory.of(59.6857, 121.0925, 88.6678);
    private final Pose path12Start = poseFactory.of(59.6857, 121.0925, 90);
    private final Pose path12 = poseFactory.of(46.4086, 121.5843, 90);
    private final Pose flower2 = poseFactory.of(46.4086, 128.5917, 90);
    private final Pose path13 = poseFactory.of(46.4086, 119.6173, 90);
    private final Pose path14Start = poseFactory.of(46.4086, 119.6173, 90);
    private final Pose path14 = poseFactory.of(59.8086, 119.9861, 90);
    private final Pose shootsetup4 = poseFactory.of(59.8086, 131.6651, 90);
    private final Pose path15 = poseFactory.of(59.9316, 107.9383, 90.2969);
    private final Pose park = poseFactory.of(14.568, 94.0465, -162.9737);

    public Command autoRoutine() {
        return sequential(
                ShooterRoutine.create(robot),

                follow(robot.pd.follower, path1()),
                follow(robot.pd.follower, path0()),
                follow(robot.pd.follower, gardengrab()),
                follow(robot.pd.follower, path1_2()),
                follow(robot.pd.follower, path2()),
                follow(robot.pd.follower, path3()),
                follow(robot.pd.follower, shootsetup2()),
                ShooterRoutine.create(robot),

                follow(robot.pd.follower, path4()),
                follow(robot.pd.follower, path5()),
                follow(robot.pd.follower, path6()),
                follow(robot.pd.follower, path7()),
                OpenFlowerIntaker.create(robot.flowerIntaker),
                follow(robot.pd.follower, flower1()),
                follow(robot.pd.follower, path8()),
                CloseFlowerIntaker.create(robot.flowerIntaker),

                follow(robot.pd.follower, path9()),
                follow(robot.pd.follower, path10()),
                follow(robot.pd.follower, shootsetup3()),
                ShooterRoutine.create(robot),

                follow(robot.pd.follower, path11()),
                follow(robot.pd.follower, path12()),
                OpenFlowerIntaker.create(robot.flowerIntaker),
                follow(robot.pd.follower, flower2()),
                follow(robot.pd.follower, path13()),
                CloseFlowerIntaker.create(robot.flowerIntaker),

                follow(robot.pd.follower, path14()),
                follow(robot.pd.follower, shootsetup4()),
                ShooterRoutine.create(robot),

                follow(robot.pd.follower, path15()),
                follow(robot.pd.follower, park())
        );
    }

    public Path path1() {
        return Paths.line(shootsetup1, path1).linear(shootsetup1, path1);
    }

    public Path path0() {
        return Paths.line(path0Start, path0).linear(path0Start, path0);
    }

    public Path gardengrab() {
        return Paths.line(path0, gardengrab).tangent();
    }

    public Path path1_2() {
        return Paths.line(path1_2Start, path1_2).linear(path1_2Start, path1_2);
    }

    public Path path2() {
        return Paths.line(path1_2, path2).tangent();
    }

    public Path path3() {
        return Paths.line(path3Start, path3).linear(path3Start, path3);
    }

    public Path shootsetup2() {
        return Paths.line(path3, shootsetup2).tangent();
    }

    public Path path4() {
        return Paths.line(path4Start, path4).linear(path4Start, path4);
    }

    public Path path5() {
        return Paths.line(path5Start, path5).linear(path5Start, path5);
    }

    public Path path6() {
        return Paths.line(path6Start, path6).linear(path6Start, path6);
    }

    public Path path7() {
        return Paths.line(path7Start, path7).linear(path7Start, path7);
    }

    public Path flower1() {
        return Paths.line(path7, flower1).tangent();
    }

    public Path path8() {
        return Paths.line(path8Start, path8).linear(path8Start, path8);
    }

    public Path path9() {
        return Paths.line(path9Start, path9).linear(path9Start, path9);
    }

    public Path path10() {
        return Paths.line(path10Start, path10).linear(path10Start, path10);
    }

    public Path shootsetup3() {
        return Paths.line(path10, shootsetup3).tangent();
    }

    public Path path11() {
        return Paths.line(shootsetup3, path11).reverseTangent();
    }

    public Path path12() {
        return Paths.line(path12Start, path12).linear(path12Start, path12);
    }

    public Path flower2() {
        return Paths.line(path12, flower2).tangent();
    }

    public Path path13() {
        return Paths.line(flower2, path13).reverseTangent();
    }

    public Path path14() {
        return Paths.line(path14Start, path14).linear(path14Start, path14);
    }

    public Path shootsetup4() {
        return Paths.line(path14, shootsetup4).tangent();
    }

    public Path path15() {
        return Paths.line(shootsetup4, path15).reverseTangent();
    }

    public Path park() {
        return Paths.line(path15, park).tangent();
    }

    @Override
    public void init() {
        Scheduler.reset();
        pose = shootsetup1;
        team = false;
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
