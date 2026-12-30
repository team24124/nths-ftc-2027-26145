package org.firstinspires.ftc.teamcode.hardware.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.pathfinder.POIs;
import org.firstinspires.ftc.teamcode.utility.AutoAim;
import org.firstinspires.ftc.teamcode.utility.PIDF;
import org.firstinspires.ftc.teamcode.utility.PoseStorage;
import org.firstinspires.ftc.teamcode.utility.ShooterTable;
import org.firstinspires.ftc.teamcode.utility.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

import java.util.Map;

@Config
public class Shooter implements SubsystemBase, TelemetryObservable {
    public static String motorName1 = "shooter";
    public static String motorName2 = "shooter2";
    public final DcMotorEx motor1, motor2;
    public final VoltageSensor vs;
    public final PIDF pidf = new PIDF();
    public static double p = 0.001;
    public static double v = 0.00045;
    public static double rpms = 1200;
    public final ShooterTable rpmTable = new ShooterTable();
    public static boolean ready = false;

    public Shooter(HardwareMap h) {
        motor1 = h.get(DcMotorEx.class, motorName1);
        motor2 = h.get(DcMotorEx.class, motorName2);
        motor2.setDirection(DcMotorSimple.Direction.REVERSE);
        motor1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        motor2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);

        vs = h.get(VoltageSensor.class, "Control Hub");
    }

    public void runShooter(boolean r, Pose pose) {
        pidf.setPV(p, v);
        double p = 0;
        double v = motor1.getVelocity();
        if (r) {
            p = calcP(v, pose);
        }

        motor1.setPower(p);
        motor2.setPower(p);

        ready = v <= rpms + 20 && v >= rpms - 20;
    }

    private double calcP(double v, Pose pose) {
        //double dist = AutoAim.getDistance(PoseStorage.team, pose);
        double rpm = rpms; //double rpm = rpmTable.getTargetRPM(dist);
        return pidf.calculate(v, rpm, vs.getVoltage());
    }

    public void overrideShooterPower(double p) {
        motor1.setPower(p);
        motor2.setPower(p);
    }

    @Override
    public String getName() {
        return "Shooter";
    }

    @Override
    public void updateTelemetry(Telemetry t) {
        t.addData("Power", motor1.getPower());
        t.addData("RPMS", motor1.getVelocity());
        t.addData("Target", rpms);
        t.addData("Ready", ready);
        t.addData("Distance", AutoAim.getDistance(PoseStorage.team, PoseStorage.pose));
    }
}
