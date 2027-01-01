package org.firstinspires.ftc.teamcode.opmodes.testing;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.pathfinder.Pathfinder;
import org.firstinspires.ftc.teamcode.utility.PoseStorage;

@Autonomous(name = "Pathfinder Test", group = "tuners")
public class PathfinderTest extends OpMode {
    private Robot r;
    private final Pathfinder pF = new Pathfinder();

    @Override
    public void init() {
        r = new Robot(hardwareMap, telemetry);
        PoseStorage.pose = r.db.pf.of(59, 9, 90);
        r.db.follower.setPose(PoseStorage.pose);
        PoseStorage.team = false;

        Scheduler.reset();
        schedule(
                sequential(
//                        follow( // get around 1" grid limitations (cant make no-go zone slightly smaller than robot)
//                                r.db.follower,
//                                Paths.line(PoseStorage.pose, r.db.pf.of(59, 10, 90)).constant(PoseStorage.pose)
//                        ),
                        follow(
                                r.db.follower,
                                pF.find(PoseStorage.pose, r.db.pf.of(59, 134.5, 270), PoseStorage.team)
                        )
                ));
    }

    @Override
    public void loop() {
        Scheduler.execute();
        r.tc.update();
        PoseStorage.pose = r.db.follower.pose();
    }

    @Override
    public void stop() {
        r.stop();
    }
}
