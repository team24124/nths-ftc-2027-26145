package org.firstinspires.ftc.teamcode.opmodes.tuning;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.hardware.Robot;

import java.util.List;

public class TestFieldCentric extends OpMode {

    private Robot robot;
    private GamepadEx g1;
    private List<LynxModule> hubs;

    @Override
    public void init() {
        robot = new Robot(hardwareMap, telemetry);
        hubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : hubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        robot = new Robot(hardwareMap, telemetry);
        g1 = new GamepadEx(gamepad1);
    }

    @Override
    public void loop() {
        for (LynxModule hub : hubs) {
            hub.clearBulkCache();
        }

        robot.pd.drive(g1.getLeftX() * 1.1, g1.getLeftY(), g1.getRightX());
        robot.tC.update();
    }

    @Override
    public void stop() {
        robot.stop();
    }
}
