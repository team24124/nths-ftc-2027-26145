package org.firstinspires.ftc.teamcode.opmodes.testing;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.hardware.Robot;
import org.firstinspires.ftc.teamcode.utility.TestingConstants;

@TeleOp(name = "Only Shooter Test", group = "tuners")
public class OnlyShooterTest extends OpMode {
    private Robot r;

    @Override
    public void init() {
        r = new Robot(hardwareMap, telemetry);
        r.db.follower.setPose(r.db.pf.of(TestingConstants.shootingPose[0], TestingConstants.shootingPose[1], TestingConstants.shootingPose[2]));
        r.g.toggleGate(true);
    }

    @Override
    public void loop() {
        r.s.runShooter(true, r.db.follower.pose());
        r.tc.update();
    }

    @Override
    public void stop() {
        r.stop();
    }
}
