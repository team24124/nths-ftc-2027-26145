package org.firstinspires.ftc.teamcode.opmodes.testing;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.commands.routines.FlowerRoutine;
import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.utility.TestingConstants;

@Autonomous(name = "Flower Routine", group = "tuners")
public class FlowerRoutineTest extends OpMode {
    private Robot r;

    @Override
    public void init() {
        r = new Robot(hardwareMap, telemetry);
        r.db.follower.setPose(r.db.pf.of(TestingConstants.flowerStartPose[0], TestingConstants.flowerStartPose[1], TestingConstants.flowerStartPose[2]));
        Scheduler.reset();
        schedule(FlowerRoutine.create(
                r,
                r.db.pf.of(TestingConstants.flowerInPose[0], TestingConstants.flowerInPose[1], TestingConstants.flowerInPose[2]),
                r.db.pf.of(TestingConstants.flowerOutPose[0], TestingConstants.flowerOutPose[1], TestingConstants.flowerOutPose[2]),
                r.db.pf.of(TestingConstants.flowerEndPose[0], TestingConstants.flowerEndPose[1], TestingConstants.flowerEndPose[2]),
                true,
                true
        ));
    }

    @Override
    public void loop() {
        Scheduler.execute();
        r.tc.update();
    }

    @Override
    public void stop() {
        Scheduler.reset();
        r.stop();
    }
}
