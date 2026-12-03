package org.firstinspires.ftc.teamcode.opmodes.tuning;

import static com.pedropathing.ivy.Scheduler.schedule;

import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.ivyCommands.ShooterRoutine;

@Autonomous(name = "tets shpooter routine", group = "tuners")
public class TestShooterRoutine extends LinearOpMode {
    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap, telemetry);
        Scheduler.reset();

        waitForStart();
        schedule(ShooterRoutine.create(robot));

        while (opModeIsActive()) {
            Scheduler.execute();
            robot.tC.update();
        }

        robot.stop();
    }
}
