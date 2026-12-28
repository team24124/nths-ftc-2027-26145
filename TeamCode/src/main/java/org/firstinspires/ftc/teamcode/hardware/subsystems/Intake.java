package org.firstinspires.ftc.teamcode.hardware.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.utility.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

@Config
public class Intake implements SubsystemBase, TelemetryObservable {
    public static double intakePower = 1;
    public static String motorName = "intake";
    public static double fullA = 0.5;
    public static double emptyA = 0;
    public static boolean dir = true;
    public final DcMotorEx motor;
    public Intake(HardwareMap h) {
        motor = h.get(DcMotorEx.class, motorName);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        motor.setDirection(dir ? DcMotorSimple.Direction.FORWARD : DcMotorSimple.Direction.REVERSE);
    }

    public void runIntake(boolean run, boolean reverse) {
        motor.setPower(run ? (reverse ? intakePower : -intakePower) : 0);
    }

    public boolean getIntakeFull() {
        return motor.getCurrent(CurrentUnit.AMPS) == fullA;
    }

    public boolean getIntakeEmpty() {
        return motor.getCurrent(CurrentUnit.AMPS) == emptyA;
    }

    public void overrideIntakePower(double p) {
        motor.setPower(p);
    }

    @Override
    public String getName() {
        return "Intake";
    }

    @Override
    public void updateTelemetry(Telemetry t) {
        double p = motor.getPower();
        t.addData("Intake Power", p);
        t.addData("Intake Direction", (p == -intakePower) ? "Reverse" : "Normal");
        t.addData("Intake Current", motor.getCurrent(CurrentUnit.AMPS));
    }
}
