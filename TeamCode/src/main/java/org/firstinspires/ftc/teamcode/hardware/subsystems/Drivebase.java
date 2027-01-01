package org.firstinspires.ftc.teamcode.hardware.subsystems;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.utility.PoseStorage;
import org.firstinspires.ftc.teamcode.utility.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

public class Drivebase implements SubsystemBase, TelemetryObservable {
    public final Follower follower;
    public final PoseFactory pf = PoseFactory.degrees();
    public Drivebase(HardwareMap h) {
        follower = Constants.create(h);
        follower.setPose(PoseStorage.pose);
        follower.update();
    }

    public void driveFC(double x, double y, double rx) {
        if (PoseStorage.team) {
            y = -y;
        } else {
            x = -x;
        }
        DrivePowers powers = ManualDrive.fieldCentric(
                y, x, -rx*0.7,
                follower.pose().heading()
        );
        ManualDrive.driveOrHold(follower, powers);
        follower.update();
    }

    public void driveRC(double x, double y, double rx) {
        ManualDrive.driveOrHold(follower, y, -x, -rx*0.7);
        follower.update();
    }

    public void calibrate() {
        if (PoseStorage.team) {
            follower.setPose(pf.of(141.5-9, 8, 0));
        } else {
            follower.setPose(pf.of(9, 141.5-8, 180));
        }
    }

    @Override
    public String getName() {
        return "Pedro Drive";
    }

    @Override
    public void updateTelemetry(Telemetry t) {
        t.addData("X", follower.pose().x());
        t.addData("Y", follower.pose().y());
        t.addData("Heading", Math.toDegrees(follower.pose().heading()));
        t.addLine();

        if (follower.currentPath() != null) {
            t.addData("Current path distance remaining", follower.distanceToEndpoint());
            t.addData("Path number", follower.pathIndex());
        }

        t.addLine();
        t.addData("Mode", follower.mode());
        t.addData("Pose", PoseStorage.pose);
        t.addData("Team", PoseStorage.team);
    }
}
