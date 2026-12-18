package org.firstinspires.ftc.teamcode.hardware;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Drivebase;
import org.firstinspires.ftc.teamcode.hardware.subsystems.FlowerIntake;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Gate;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Intake;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Turret;
import org.firstinspires.ftc.teamcode.utility.PoseStorage;
import org.firstinspires.ftc.teamcode.utility.TelemetryControl;

public class Robot {
    public final Drivebase db;
    public final FlowerIntake fi;
    public final Gate g;
    public final Intake i;
    public final Shooter s;
    public final Turret t;
    public final TelemetryControl tc;
    public Robot(HardwareMap h, Telemetry te) {
        db = new Drivebase(h);
        fi = new FlowerIntake(h);
        g = new Gate(h);
        i = new Intake(h);
        s = new Shooter(h);
        t = new Turret(h);
        tc = new TelemetryControl(te);

        tc
                .subscribe(db)
                .subscribe(s)
                .subscribe(t)
                .subscribe(g)
                .subscribe(fi)
                .subscribe(i);

        tc.update();
    }

    public void stop() {
        db.follower.stop();
        i.overrideIntakePower(0);
        s.overrideShooterPower(0);
        t.overrideTurretMotorPower(0);
        tc.unsubscribeAll();
        PoseStorage.pose = db.follower.pose();
    }
}
