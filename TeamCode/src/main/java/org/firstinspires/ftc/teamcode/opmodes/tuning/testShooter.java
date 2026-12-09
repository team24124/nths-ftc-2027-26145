package org.firstinspires.ftc.teamcode.opmodes.tuning;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.Robot;

@TeleOp (group = "tuners", name = "Shooter Test")
public class testShooter extends OpMode {
    Robot robot;
    @Override
    public void init() {
        robot = new Robot(hardwareMap, telemetry);
        robot.gate.toggleGate(true);
    }

    @Override
    public void loop() {
        robot.shooter.run(true);
        robot.intake.run(true);
        robot.tC.update();
    }

    @Override
    public void stop() {
        robot.stop();
    }
}
