package org.firstinspires.ftc.teamcode.opmodes.tele;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;
import static org.firstinspires.ftc.teamcode.utility.AutoAim.autoAim;
import static org.firstinspires.ftc.teamcode.utility.PoseStorage.pose;
import static org.firstinspires.ftc.teamcode.utility.PoseStorage.team;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.utility.AutoAim;

import java.util.List;

@TeleOp(name = "Teleop 2c Robot Centric", group = "Backup")
public class Tele2cRC extends OpMode {
    private Robot robot;
    private GamepadEx g1, g2;

    private List<LynxModule> hubs;
    @Override
    public void init() {
        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : hubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        robot = new Robot(hardwareMap, telemetry);
        g1 = new GamepadEx(gamepad1);
        g2 = new GamepadEx(gamepad2);
    }

    @Override
    public void loop() {
        for (LynxModule hub : hubs) {
            hub.clearBulkCache();
        }

        robot.intake.run(g2.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) >= 0.1);
        robot.intake.reverse(g2.isDown(GamepadKeys.Button.LEFT_BUMPER));

        robot.shooter.run(g2.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) >= 0.1);
        robot.shooter.reverse(g2.isDown(GamepadKeys.Button.RIGHT_BUMPER));

        robot.gate.toggleGate(g2.isDown(GamepadKeys.Button.A));

        robot.flowerIntaker.toggleFlowerIntaker(g2.isDown(GamepadKeys.Button.B));

        if (g1.isDown(GamepadKeys.Button.DPAD_UP)) {
            robot.pd.follower.follow(AutoAim.autoAim(team, robot.pd.follower.pose()));
        } else {
            robot.pd.driveRC(g1.getLeftX() * 1.1, g1.getLeftY(), g1.getRightX());
        }

        if (g1.wasJustPressed(GamepadKeys.Button.X)) {
            robot.pd.calibrate(team);
        }

        if (g1.wasJustPressed(GamepadKeys.Button.Y)) {
            team = !team;
        }

        robot.tC.update();
        robot.pd.follower.update();
        pose = robot.pd.getPose();
    }

    @Override
    public void stop() {
        robot.stop();
    }
}
