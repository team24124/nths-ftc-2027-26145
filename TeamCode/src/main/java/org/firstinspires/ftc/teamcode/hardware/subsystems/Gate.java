package org.firstinspires.ftc.teamcode.hardware.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utility.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

@Config
public class Gate implements SubsystemBase, TelemetryObservable {
    public static double openPos = 1;
    public static double closePos = 0.5;
    public final Servo servo;
    public static String servoName = "gate";
    public Gate(HardwareMap h) {
        servo = h.get(Servo.class, servoName);
        servo.setPosition(closePos);
    }
    public void toggleGate(boolean open) {
        servo.setPosition(open ? openPos : closePos);
    }

    public boolean getServoState() {
        return servo.getPosition() == openPos;
    }

    public void overrideServoPos(double p) {
        servo.setPosition(p);
    }

    @Override
    public String getName() {
        return "Gate";
    }

    @Override
    public void updateTelemetry(Telemetry t) {
        double gp = servo.getPosition();
        t.addData("Gate Position", gp);
        t.addData("Gate State", (gp == openPos) ? "Open" : "Closed");
    }
}
