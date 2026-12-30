package org.firstinspires.ftc.teamcode.hardware.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utility.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

@Config
public class FlowerIntake implements SubsystemBase, TelemetryObservable {
    public final Servo servo;
    public static double upPos = 0.5;
    public static double downPos = 0.6;
    public static String servoName = "flower";
    public FlowerIntake(HardwareMap h) {
        servo = h.get(Servo.class, servoName);
        servo.setPosition(upPos);
    }

    public void toggleFlowerIntaker(boolean toggle) {
        servo.setPosition(toggle ? downPos : upPos);
    }

    public boolean getServoState() {
        return servo.getPosition() == downPos;
    }

    public void overrideServoPos(double p) {
        servo.setPosition(p);
    }

    @Override
    public String getName() {
        return "Flower Intaker";
    }

    @Override
    public void updateTelemetry(Telemetry t) {
        double p = servo.getPosition();
        t.addData("Servo Position", p);
        t.addData("State", (p == downPos) ? "Down" : "Up");
    }
}
