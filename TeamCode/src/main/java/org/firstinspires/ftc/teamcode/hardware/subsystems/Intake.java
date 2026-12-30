package org.firstinspires.ftc.teamcode.hardware.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.utility.MovingAverage;
import org.firstinspires.ftc.teamcode.utility.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

@Config
public class Intake implements SubsystemBase, TelemetryObservable {
    public static double intakePower = 1;
    public static String motorName = "intake";
    public static double fullA = 2.8;
    public static double emptyA = 2.2;
    public static boolean dir = false;
    public final DcMotorEx motor;
    private final int cAvgCount = 50;
    private final MovingAverage cAvg = new MovingAverage(cAvgCount);
    public Intake(HardwareMap h) {
        motor = h.get(DcMotorEx.class, motorName);
        motor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        motor.setDirection(dir ? DcMotorSimple.Direction.FORWARD : DcMotorSimple.Direction.REVERSE);
        cAvg.reset();
    }

    public void runIntake(boolean run, boolean reverse) {
        motor.setPower(run ? (reverse ? -intakePower : intakePower) : 0);
    }

    public boolean getIntakeFull() {
        double check = cAvg.next(motor.getCurrent(CurrentUnit.AMPS));
        return cAvg.getCount() == cAvgCount && check >= fullA;
    }

    public boolean getIntakeEmpty() {
        double check = cAvg.next(motor.getCurrent(CurrentUnit.AMPS));
        return cAvg.getCount() == cAvgCount && check <= emptyA;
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
        t.addData("Average Current", cAvg.next(motor.getCurrent(CurrentUnit.AMPS)));
    }
}
