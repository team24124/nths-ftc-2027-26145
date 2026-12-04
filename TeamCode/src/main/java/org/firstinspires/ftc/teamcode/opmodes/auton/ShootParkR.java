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

@Autonomous(name = "Shoot Park Red", group = "Autonomous")
public class ShootParkR extends OpMode {
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose autothing = poseFactory.of(58.5549, 8.7861, 270);
    private final Pose path1 = poseFactory.of(23.1799, 33.6417, 270);
    private final Pose point2Start = poseFactory.of(23.1799, 33.6417, 270);
    private final Pose point2 = poseFactory.of(15.1586, 94.526, 270);

    private Robot robot;

    // Autonomous routine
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
        return Paths.line(point2Start, point2).linear(point2Start, point2);
    }

    @Override
    public void init() {
        Scheduler.reset();
        pose = autothing;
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
