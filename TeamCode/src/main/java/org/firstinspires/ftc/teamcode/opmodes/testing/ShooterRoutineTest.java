package org.firstinspires.ftc.teamcode.opmodes.testing;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.commands.routines.ShooterRoutine;
import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.utility.TestingConstants;

@Autonomous(name = "Shooter Routine", group = "tuners")
public class ShooterRoutineTest extends OpMode {
    private Robot r;

    @Override
    public void init() {
        r = new Robot(hardwareMap, telemetry);
        r.db.follower.setPose(r.db.pf.of(TestingConstants.shootingPose[0], TestingConstants.shootingPose[1], TestingConstants.shootingPose[2]));
        Scheduler.reset();
        schedule(ShooterRoutine.create(r, true));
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
