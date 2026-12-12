package org.firstinspires.ftc.teamcode.ivyCommands;

import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.repeat;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.Robot;

//ur a bum btw
@Config
public class ShooterRoutineRapid {
    public static double CLOSE_MS = 500;
    public static double OPEN_MS = 200;
    public static double FINAL_OPEN_MS = 2000;

    public static Command create(Robot robot) {
        return race(
                    RunShooter.create(robot.shooter),
                    RunIntake.create(robot.intake),
                    sequential(
                            waitMs(CLOSE_MS),
                            OpenGate.create(robot.gate),
                            waitMs(FINAL_OPEN_MS),
                            CloseGate.create(robot.gate)
                    )
        );
    }
}
