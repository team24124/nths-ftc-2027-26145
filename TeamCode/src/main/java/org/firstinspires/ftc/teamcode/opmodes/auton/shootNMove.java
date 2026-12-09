package org.firstinspires.ftc.teamcode.opmodes.auton;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.ivyCommands.RunDB;
import org.firstinspires.ftc.teamcode.ivyCommands.ShooterRoutine;

@Autonomous(name = "Shoot Move Forward", group = "Autonomous")
public class shootNMove extends LinearOpMode {

    @Override
    public void runOpMode() {
        Robot robot = new Robot(hardwareMap, telemetry);
        Scheduler.reset();

        waitForStart();
        schedule(sequential(
                waitMs(15000),
                ShooterRoutine.create(robot),
                deadline(waitMs(600), RunDB.create(robot.drivetrain, -0.5, -0.5, -0.5, -0.5))
        ));
        while (opModeIsActive()) {
            Scheduler.execute();
            robot.tC.update();
        }

        robot.stop();
    }
}
