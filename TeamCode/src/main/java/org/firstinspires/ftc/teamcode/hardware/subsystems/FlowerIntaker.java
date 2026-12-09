package org.firstinspires.ftc.teamcode.hardware.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utility.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

@Config
public class FlowerIntaker implements SubsystemBase, TelemetryObservable {
    public static double upPos = 0;
    public static double downPos = 0.485;
    private Servo servo;
    public FlowerIntaker(HardwareMap hw) {
        this.servo = hw.get(Servo.class, "flower");
        this.servo.setPosition(upPos);
    }

    public void toggleFlowerIntaker(boolean thing) {
        if (thing) {
            this.servo.setPosition(downPos);
        } else {
            this.servo.setPosition(upPos);
        }
    }

    public double getPos() {return servo.getPosition();}

    @Override
    public String getName() {
        return "Flower Intaker";
    }

    @Override
    public void updateTelemetry(Telemetry t) {
        t.addData("Pos", this.servo.getPosition());
        t.addLine();
    }
}
