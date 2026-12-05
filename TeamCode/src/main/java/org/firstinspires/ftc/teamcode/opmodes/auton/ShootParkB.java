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

@Autonomous(name = "Shoot Park Blue", group = "Autonomous")
public class ShootParkB extends OpMode{
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose autothing = poseFactory.of(83.1604, 132.1098, 90);
    private final Pose path1 = poseFactory.of(124.7866, 112.33, 90);
    private final Pose point2 = poseFactory.of(127.6696, 50.8957, 92.6868);

    private Robot robot;

    public Command autoRoutine() {
        return sequential(
                //ShooterRoutine.create(robot),
                follow(robot.pd.follower, path1()),
                follow(robot.pd.follower, path2())
        );
    }

    public Path path1() {
        return Paths.line(autothing, path1).linear(autothing, path1);
    }

    public Path path2() {
        return Paths.line(path1, point2).reverseTangent();
    }

    @Override
    public void init() {
        Scheduler.reset();
        pose = autothing;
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
