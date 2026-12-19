package org.firstinspires.ftc.teamcode.opmodes.tele;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.pedropathing.ivy.Scheduler;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.utility.AutoAim;
import org.firstinspires.ftc.teamcode.utility.PoseStorage;

import java.util.List;

@TeleOp(name = "Tele 1c Robot C", group = "rc")
public class Tele1cRC extends OpMode {
    private Robot robot;
    private GamepadEx g1;
    private List<LynxModule> hubs;

    @Override
    public void init() {
        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : hubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        robot = new Robot(hardwareMap, telemetry);
        g1 = new GamepadEx(gamepad1);
        robot.db.follower.setPose(PoseStorage.pose);
    }

    @Override
    public void loop() {
        for (LynxModule hub : hubs) {
            hub.clearBulkCache();
        }

        boolean bugs = false;

        robot.i.runIntake(g1.getTrigger(GamepadKeys.Trigger.LEFT_TRIGGER) >= 0.1, g1.getButton(GamepadKeys.Button.LEFT_BUMPER));
        robot.s.runShooter(g1.getTrigger(GamepadKeys.Trigger.RIGHT_TRIGGER) >= 0.1, robot.db.follower.pose());
        robot.g.toggleGate(g1.isDown(GamepadKeys.Button.A));
        robot.fi.toggleFlowerIntaker(g1.isDown(GamepadKeys.Button.B));

        if (g1.isDown(GamepadKeys.Button.DPAD_UP)) {
            robot.db.follower.hold(AutoAim.calc(PoseStorage.team, PoseStorage.pose));
        } else {
            robot.db.driveRC(g1.getLeftX(), g1.getLeftY(), g1.getRightX());
        }
        if (g1.wasJustPressed(GamepadKeys.Button.X)) {robot.db.calibrate();}
        if (g1.wasJustPressed(GamepadKeys.Button.Y)) {PoseStorage.team = !PoseStorage.team;}

        robot.tc.update();
        robot.db.follower.update();
        PoseStorage.pose = robot.db.follower.pose();
    }

    @Override
    public void stop() {
        robot.stop();
    }
}
