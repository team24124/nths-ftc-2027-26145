package org.firstinspires.ftc.teamcode.hardware.subsystems;

import static org.firstinspires.ftc.teamcode.utility.PoseStorage.pose;
import static org.firstinspires.ftc.teamcode.utility.PoseStorage.team;

import com.arcrobotics.ftclib.command.SubsystemBase;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.drivetrain.DrivePowers;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.ManualDrive;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

public class PedroDrive extends SubsystemBase implements TelemetryObservable {
    public final Follower follower;
    private final PoseFactory pf = PoseFactory.degrees();
    public PedroDrive(HardwareMap HM) {
        follower = Constants.create(HM);
        follower.setPose(pose);
        follower.update();
    }

    public void drive(double x, double y, double rx) {
        if (team) {
            y = -y;
        } else {
            x = -x;
        }
        DrivePowers powers = ManualDrive.fieldCentric(
                y, x, -rx,
                follower.pose().heading()
        );
        ManualDrive.driveOrHold(follower, powers);
        follower.update();
    }

    public void driveRC(double x, double y, double rx) {
        ManualDrive.driveOrHold(follower, y, -x, -rx);
        follower.update();
    }

    public Pose getPose() {
        return follower.pose();
    }

    public void stop() {
        follower.stop();
    }

    public void calibrate(boolean team) {
        if (team) {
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

        if (follower.currentPath() != null) {
            t.addData("Current path distance remaining", follower.distanceToEndpoint());
            t.addData("Path number", follower.pathIndex());
        }

        t.addData("Mode", follower.mode());
        t.addData("Pose", pose);
        t.addData("Team", team);
        t.addLine();
    }
}
