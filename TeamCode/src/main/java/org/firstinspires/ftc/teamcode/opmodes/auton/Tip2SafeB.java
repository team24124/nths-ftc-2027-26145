package org.firstinspires.ftc.teamcode.opmodes.auton;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.deadline;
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
import org.firstinspires.ftc.teamcode.ivyCommands.ShooterRoutineRapid;

@Autonomous(name = "Tip Safe 2 B", group = "Autonomous")
public class Tip2SafeB extends OpMode {
    private Robot robot;
    private final PoseFactory poseFactory = PoseFactory.degrees().mirrorX(70.75).mirrorY(70.75);

    private final Pose start = poseFactory.of(56, 8, 270);
    private final Pose path1 = poseFactory.of(56.1965, 33.4451, 270);
    private final Pose point2 = poseFactory.of(23.5833, 33.901, 270);
    private final Pose point3 = poseFactory.of(23.7799, 46.528, 270);
    private final Pose point4 = poseFactory.of(10.25, 45.1349, 180);
    private final Pose flowerpick = poseFactory.of(10.5, 45.1349, 180);
    private final Pose point5 = poseFactory.of(24.8608, 45.9384, 180);
    private final Pose point6 = poseFactory.of(25.3521, 118.8502, 90);
    private final Pose point7 = poseFactory.of(54, 118.7028, 90);
    private final Pose point8 = poseFactory.of(54, 127.5, 90);
    private final Pose point9 = poseFactory.of(54, 118.8502, 90);
    private final Pose point10 = poseFactory.of(44, 118.5063, 90);
    private final Pose point11 = poseFactory.of(44, 126, 90);
    private final Pose flowerpick2 = poseFactory.of(44, 125.75, 90);
    private final Pose point12 = poseFactory.of(46.9701, 117.8675, 90);
    private final Pose point13 = poseFactory.of(54, 118.0641, 90);
    private final Pose point14 = poseFactory.of(54, 127.5, 90);
    private final Pose point15 = poseFactory.of(54, 115.2144, 90);
    private final Pose point16 = poseFactory.of(11.413, 118.1276, 90);

    // Autonomous routine
    public Command autoRoutine() {
        return sequential(
                ShooterRoutineRapid.create(robot),
                follow(robot.pd.follower, path1()),
                follow(robot.pd.follower, path2()),
                follow(robot.pd.follower, path3()),
                race(
                    OpenFlowerIntaker.create(robot.flowerIntaker),
                    sequential(
                            race(
                                    RunIntake.create(robot.intake),
                                    sequential(
                                            waitMs(500),
                                            deadline(
                                                    waitMs(1000 + ConstantsAuto.intakeTime),
                                                    sequential(
                                                            follow(robot.pd.follower, path4()),
                                                            follow(robot.pd.follower, flower()),
                                                            follow(robot.pd.follower, flowerBack()),
                                                            follow(robot.pd.follower, flower()),
                                                            follow(robot.pd.follower, flowerBack()),
                                                            follow(robot.pd.follower, flower()),
                                                            follow(robot.pd.follower, flowerBack()),
                                                            follow(robot.pd.follower, flower()),
                                                            follow(robot.pd.follower, flowerBack()),
                                                            follow(robot.pd.follower, flower()),
                                                            follow(robot.pd.follower, flowerBack())
                                                    )
                                            ),
                                            follow(robot.pd.follower, path5())
                                    )
                            ),
                            follow(robot.pd.follower, path6()),
                            follow(robot.pd.follower, path7()),
                            follow(robot.pd.follower, path8()),
                            ShooterRoutineRapid.create(robot),
                            follow(robot.pd.follower, path9()),
                            follow(robot.pd.follower, path10()),
                            race(
                                    RunIntake.create(robot.intake),
                                    sequential(
                                            waitMs(500),
                                            deadline(
                                                    waitMs(1000 + ConstantsAuto.intakeTime),
                                                    sequential(
                                                            follow(robot.pd.follower, path11()),
                                                            follow(robot.pd.follower, flower2()),
                                                            follow(robot.pd.follower, flowerBack2()),
                                                            follow(robot.pd.follower, flower2()),
                                                            follow(robot.pd.follower, flowerBack2()),
                                                            follow(robot.pd.follower, flower2()),
                                                            follow(robot.pd.follower, flowerBack2()),
                                                            follow(robot.pd.follower, flower2()),
                                                            follow(robot.pd.follower, flowerBack2()),
                                                            follow(robot.pd.follower, flower2()),
                                                            follow(robot.pd.follower, flowerBack2())
                                                    )
                                            ),
                                            follow(robot.pd.follower, path12())
                                    )
                            ),
                            follow(robot.pd.follower, path13()),
                            follow(robot.pd.follower, path14()),
                            ShooterRoutineRapid.create(robot),
                            follow(robot.pd.follower, path15())
                    )

                ),
                follow(robot.pd.follower, path16())
        );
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

    public Path path1() {
        return Paths.line(start, path1).constant(path1);
    }

    public Path path2() {
        return Paths.line(path1, point2).constant(point2);
    }

    public Path path3() {
        return Paths.line(point2, point3).constant(point3);
    }

    public Path path4() {
        return Paths.line(point3, point4).constant(point4);
    }
    public Path flower() {
        return Paths.line(point4, flowerpick).constant(point4);
    }
    public Path flowerBack() {
        return Paths.line(flowerpick, point4).constant(flowerpick);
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

    public Path path11() {
        return Paths.line(point10, point11).constant(point11);
    }
    public Path flower2() {
        return Paths.line(point11, flowerpick2).constant(point11);
    }
    public Path flowerBack2() {return Paths.line(flowerpick2, point11).constant(flowerpick2);}
    public Path path12() {
        return Paths.line(point11, point12).constant(point12);
    }

    public Path path13() {
        return Paths.line(point12, point13).constant(point13);
    }

    public Path path14() {
        return Paths.line(point13, point14).constant(point14);
    }

    public Path path15() {
        return Paths.line(point14, point15).constant(point15);
    }

    public Path path16() {
        return Paths.line(point15, point16).constant(point16);
    }
}
