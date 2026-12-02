package org.firstinspires.ftc.teamcode.ivyCommands;

import static com.pedropathing.ivy.commands.Commands.infinite;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.repeat;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.Robot;

@Config
public class ShooterRoutine {
    public static double CLOSE_MS = 500;
    public static double OPEN_MS = 300;
    public static double FINAL_OPEN_MS = 500;

    public static Command create(Robot robot) {
        return sequential(
                CloseGate.create(robot.gate),
                race(
                        infinite(() -> RunShooter.create(robot.shooter)),
                        infinite(() -> RunIntake.create(robot.intake)),
                        sequential(
                                repeat(
                                        sequential(
                                                waitMs(CLOSE_MS),
                                                OpenGate.create(robot.gate),
                                                waitMs(OPEN_MS),
                                                CloseGate.create(robot.gate)
                                        ), 3
                                ),

                                waitMs(CLOSE_MS),
                                OpenGate.create(robot.gate),
                                waitMs(FINAL_OPEN_MS),
                                CloseGate.create(robot.gate)
                        )
                )
        );
    }
}
